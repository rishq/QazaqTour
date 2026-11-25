package defpackage;

import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yn2 implements ho8 {
    public final /* synthetic */ byte b = 0;
    public final nzn c;
    public final /* synthetic */ v0s d;

    public yn2(final zn2 zn2Var) {
        final byte b = 1;
        this.d = zn2Var;
        this.c = new nzn() { // from class: wn2
            @Override // defpackage.nzn
            public final void a(Object obj) {
                byte b2 = b;
                v0s v0sVar = zn2Var;
                switch (b2) {
                    case 0:
                        rt60 rt60Var = (rt60) v0sVar;
                        l8i l8iVar = (l8i) obj;
                        if (l8iVar != null) {
                            l8iVar.getLifecycle().a(new xn2(rt60Var, (byte) 0));
                            break;
                        }
                        break;
                    default:
                        zn2 zn2Var2 = (zn2) v0sVar;
                        l8i l8iVar2 = (l8i) obj;
                        if (l8iVar2 != null) {
                            l8iVar2.getLifecycle().a(new xn2(zn2Var2, (byte) 1));
                            break;
                        }
                        break;
                }
            }
        };
    }

    @Override // defpackage.ho8
    public final void h6(l8i l8iVar) {
        byte b = this.b;
        nzn nznVar = this.c;
        v0s v0sVar = this.d;
        l8iVar.getClass();
        switch (b) {
            case 0:
                ((Fragment) ((rt60) v0sVar).b).getViewLifecycleOwnerLiveData().f((wn2) nznVar);
                break;
            default:
                ((zn2) v0sVar).b.getViewLifecycleOwnerLiveData().f((wn2) nznVar);
                break;
        }
    }

    @Override // defpackage.ho8
    public final void onDestroy(l8i l8iVar) {
        byte b = this.b;
        nzn nznVar = this.c;
        v0s v0sVar = this.d;
        switch (b) {
            case 0:
                ((Fragment) ((rt60) v0sVar).b).getViewLifecycleOwnerLiveData().j((wn2) nznVar);
                break;
            default:
                ((zn2) v0sVar).b.getViewLifecycleOwnerLiveData().j((wn2) nznVar);
                break;
        }
    }

    public yn2(final rt60 rt60Var) {
        final byte b = 0;
        this.d = rt60Var;
        this.c = new nzn() { // from class: wn2
            @Override // defpackage.nzn
            public final void a(Object obj) {
                byte b2 = b;
                v0s v0sVar = rt60Var;
                switch (b2) {
                    case 0:
                        rt60 rt60Var2 = (rt60) v0sVar;
                        l8i l8iVar = (l8i) obj;
                        if (l8iVar != null) {
                            l8iVar.getLifecycle().a(new xn2(rt60Var2, (byte) 0));
                            break;
                        }
                        break;
                    default:
                        zn2 zn2Var2 = (zn2) v0sVar;
                        l8i l8iVar2 = (l8i) obj;
                        if (l8iVar2 != null) {
                            l8iVar2.getLifecycle().a(new xn2(zn2Var2, (byte) 1));
                            break;
                        }
                        break;
                }
            }
        };
    }
}
