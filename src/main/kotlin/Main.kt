package org.bread_experts_group

import org.bread_experts_group.bread_systems_library.ffm.Structure
import org.bread_experts_group.bread_systems_library.ffm.c.types.Pointer
import org.bread_experts_group.bread_systems_library.ffm.c.types.indirectPointer
import org.bread_experts_group.bread_systems_library.ffm.c.types.void
import org.bread_experts_group.bread_systems_library.ffm.get
import org.bread_experts_group.bread_systems_library.ffm.util.nullTerminated
import org.bread_experts_group.bread_systems_library.ffm.windows.WindowsCleaningArena
import org.bread_experts_group.bread_systems_library.ffm.windows.library.ComBase
import org.bread_experts_group.bread_systems_library.ffm.windows.library.Kernel32
import org.bread_experts_group.bread_systems_library.ffm.windows.library.KernelBase
import org.bread_experts_group.bread_systems_library.ffm.windows.models.com.windows_ui_xaml.IApplicationStatics
import org.bread_experts_group.bread_systems_library.ffm.windows.models.handleResult
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.UINT32
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.guiddef.GUID
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.hstring.HSTRING
import org.bread_experts_group.bread_systems_library.ffm.windows.types.structs.roapi.RO_INIT_SINGLETHREADED
import org.bread_experts_group.bread_systems_library.ffm.windows.types.structs.roapi.RO_INIT_TYPE
import org.bread_experts_group.bread_systems_library.ffm.windows.util.fillGUID
import org.bread_experts_group.mddbootstrap.MddBootstrapInitializeOptions
import org.bread_experts_group.mddbootstrap.MddBootstrapInitializeOptions_None
import org.bread_experts_group.microsoft.windowsappruntime.Bootstrap
import java.lang.foreign.Arena
import java.lang.foreign.Linker
import java.lang.foreign.SymbolLookup
import java.util.UUID
import kotlin.io.path.Path

val linker: Linker = Linker.nativeLinker()
val msWinAppRTBootstrap = get<Bootstrap>(
    SymbolLookup.libraryLookup(Path("./native/Microsoft.WindowsAppRuntime.Bootstrap.dll"), Arena.global()),
    linker
)
val comBase = get<ComBase>(SymbolLookup.libraryLookup("ComBase.dll", Arena.global()), linker)
val k32 = get<Kernel32>(SymbolLookup.libraryLookup("Kernel32.dll", Arena.global()), linker)
val kBase = get<KernelBase>(SymbolLookup.libraryLookup("KernelBase.dll", Arena.global()), linker)

fun main() {
    val cleaning = WindowsCleaningArena(k32, kBase)
    handleResult(
        k32,
        msWinAppRTBootstrap.MddBootstrapInitialize2!!(
            UINT32(0x00020000),
            null,
            Structure(cleaning, linker),
            MddBootstrapInitializeOptions(MddBootstrapInitializeOptions_None)
        )
    )
    handleResult(
        k32,
        comBase.RoInitialize!!(
            RO_INIT_TYPE(RO_INIT_SINGLETHREADED)
        )
    )

    val applicationStatics = indirectPointer<Pointer<IApplicationStatics>>(cleaning, linker).also {
        val classIdPtr = indirectPointer<HSTRING>(cleaning, linker)
        val classId = "Windows.UI.Xaml.Application"
        handleResult(
            k32,
            comBase.WindowsCreateString!!(
                nullTerminated(cleaning, classId, Charsets.UTF_16LE, linker),
                UINT32(classId.length),
                classIdPtr
            )
        )
        val guidPtr = Pointer<GUID>(cleaning, linker)
        guidPtr.value.fillGUID(UUID.fromString(IApplicationStatics.UUID))
        val hString = classIdPtr.value
        handleResult(
            k32,
            @Suppress("UNCHECKED_CAST")
            comBase.RoGetActivationFactory!!(
                hString,
                guidPtr,
                it as Pointer<void>
            )
        )
        handleResult(
            k32,
            comBase.WindowsDeleteString!!(hString)
        )
    }.value.value
//    handleResult(
//        k32,
//        applicationStatics.Start()
//    )
}