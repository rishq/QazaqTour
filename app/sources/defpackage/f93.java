package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f93 extends n76 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f93(r86 r86Var, byte b) {
        super(r86Var);
        this.b = b;
    }

    @Override // defpackage.n76
    public final int a() {
        switch (this.b) {
            case 0:
                return 6;
            case 1:
                return 5;
            case 2:
                return 7;
            case 3:
                return 7;
            default:
                return 9;
        }
    }

    @Override // defpackage.n76
    public final boolean b(t930 t930Var) {
        switch (this.b) {
            case 0:
                return t930Var.j.b;
            case 1:
                return t930Var.j.d;
            case 2:
                return t930Var.j.a == l0n.CONNECTED;
            case 3:
                l0n l0nVar = t930Var.j.a;
                if (l0nVar != l0n.UNMETERED) {
                    return Build.VERSION.SDK_INT >= 30 && l0nVar == l0n.TEMPORARILY_UNMETERED;
                }
                return true;
            default:
                return t930Var.j.e;
        }
    }

    @Override // defpackage.n76
    public final boolean c(Object obj) {
        boolean zBooleanValue;
        switch (this.b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                uym uymVar = (uym) obj;
                uymVar.getClass();
                return (uymVar.a && uymVar.b) ? false : true;
            case 3:
                uym uymVar2 = (uym) obj;
                uymVar2.getClass();
                return !uymVar2.a || uymVar2.c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }
}
