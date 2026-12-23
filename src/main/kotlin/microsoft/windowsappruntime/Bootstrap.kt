@file:Suppress("PropertyName")

package org.bread_experts_group.microsoft.windowsappruntime

import org.bread_experts_group.bread_systems_library.ffm.LibrarySource
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.HRESULT
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.UINT32
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.winnt.PCWSTR
import org.bread_experts_group.bread_systems_library.ffm.windows.types.structs.appmodel.PACKAGE_VERSION
import org.bread_experts_group.mddbootstrap.MddBootstrapInitializeOptions
import java.lang.foreign.Linker

data class Bootstrap(
    override val linker: Linker,
    val MddBootstrapInitialize2: ((majorMinorVersion: UINT32, versionTag: PCWSTR?, minVersion: PACKAGE_VERSION, options: MddBootstrapInitializeOptions) -> HRESULT)?,

) : LibrarySource