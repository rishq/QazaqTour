package defpackage;

import androidx.activity.ComponentActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zf5 implements f8i {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zf5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ComponentActivity.m((h4o) obj2, (ComponentActivity) obj, l8iVar, j7iVar);
                break;
            default:
                u7i u7iVar = (u7i) obj2;
                m7h m7hVar = (m7h) obj;
                if (l8iVar.getLifecycle().b() == k7i.DESTROYED) {
                    m7hVar.a(null);
                    u7iVar.a();
                    break;
                } else {
                    int iCompareTo = l8iVar.getLifecycle().b().compareTo(u7iVar.b);
                    fi9 fi9Var = u7iVar.c;
                    if (iCompareTo < 0) {
                        fi9Var.a = true;
                        break;
                    } else if (fi9Var.a) {
                        if (!fi9Var.b) {
                            fi9Var.a = false;
                            fi9Var.a();
                        } else {
                            k530.f("Cannot resume a finished dispatcher");
                        }
                        break;
                    }
                }
                break;
        }
    }
}
