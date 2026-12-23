package org.bread_experts_group

import org.bread_experts_group.bread_systems_library.ffm.c.types.Pointer
import org.bread_experts_group.bread_systems_library.ffm.c.types.void
import org.bread_experts_group.bread_systems_library.ffm.windows.models.com.windows_ui_xaml.IApplicationInitializationCallback
import org.bread_experts_group.bread_systems_library.ffm.windows.models.com.windows_ui_xaml.IApplicationInitializationCallbackParams
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.HRESULT
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.ULONG
import org.bread_experts_group.bread_systems_library.ffm.windows.types.defs.guiddef.REFIID
import java.lang.foreign.MemorySegment

class TestCOM(
    override val segment: MemorySegment
) : IApplicationInitializationCallback() {
    override fun AddRef(): ULONG {
        TODO("Not yet implemented")
    }

    override fun Release(): ULONG {
        TODO("Not yet implemented")
    }

    override fun QueryInterface(riid: REFIID, ppvObject: Pointer<void>?): HRESULT {
        TODO("Not yet implemented")
    }

    override fun Invoke(p: Pointer<IApplicationInitializationCallbackParams>?): HRESULT {
        TODO("Not yet implemented")
    }
}