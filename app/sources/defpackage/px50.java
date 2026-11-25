package defpackage;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class px50 extends x460 {
    public Task i;

    @Override // defpackage.x460
    public final String b() {
        Task task = this.i;
        return task == null ? "" : task.toString();
    }

    @Override // defpackage.x460
    public final void c() {
        this.i = null;
    }
}
