package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oj50 implements pq30, o450 {
    public ue40 b;

    @Override // defpackage.o450
    public final synchronized void C() {
    }

    @Override // defpackage.pq30
    public final synchronized void f0() {
        ue40 ue40Var = this.b;
        if (ue40Var != null) {
            try {
                ue40Var.n();
            } catch (RemoteException e) {
                zvz.X("Remote Exception at onAdClicked.", e);
            }
        }
    }

    @Override // defpackage.o450
    public final synchronized void p0() {
        ue40 ue40Var = this.b;
        if (ue40Var != null) {
            try {
                ue40Var.n();
            } catch (RemoteException e) {
                zvz.X("Remote Exception at onPhysicalClick.", e);
            }
        }
    }
}
