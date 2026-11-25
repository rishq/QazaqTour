package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zxo implements k4o, i4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bl20 c;

    public /* synthetic */ zxo(bl20 bl20Var, byte b) {
        this.b = b;
        this.c = bl20Var;
    }

    @Override // defpackage.k4o
    public final void a(int i, long j) {
        byte b = this.b;
        bl20 bl20Var = this.c;
        switch (b) {
            case 0:
                l85 l85Var = (l85) bl20Var;
                l85Var.getClass();
                ln1.f0(a930.G(l85Var), null, null, new z75(l85Var, j, i, null, (byte) 0), 3);
                break;
            case 1:
                l85 l85Var2 = (l85) bl20Var;
                l85Var2.getClass();
                ln1.f0(a930.G(l85Var2), null, null, new z75(l85Var2, j, i, null, (byte) 0), 3);
                break;
            default:
                oew oewVar = (oew) bl20Var;
                oewVar.getClass();
                ln1.f0(a930.G(oewVar), null, null, new z75(oewVar, j, i, null, (byte) 1), 3);
                break;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if ((obj instanceof k4o) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof k4o) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof k4o) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        switch (this.b) {
            case 0:
                return new v4e(2, (l85) this.c, l85.class, "blockUser", "blockUser(JI)V", 0);
            case 1:
                return new v4e(2, (l85) this.c, l85.class, "blockUser", "blockUser(JI)V", 0);
            default:
                return new v4e(2, (oew) this.c, oew.class, "blockUser", "blockUser(JI)V", 0);
        }
    }

    public final int hashCode() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
