package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ixd implements nzn, i4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ ixd(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // defpackage.nzn
    public final /* synthetic */ void a(Object obj) throws Exception {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                ((gd8) function1).invoke(obj);
                break;
            case 1:
                ((qfi) function1).invoke(obj);
                break;
            case 2:
                ((kpi) function1).invoke(obj);
                break;
            case 3:
                ((oco) function1).invoke(obj);
                break;
            case 4:
                ((qfs) function1).invoke(obj);
                break;
            case 5:
                ((tc00) function1).invoke(obj);
                break;
            default:
                ((cc1) function1).invoke(obj);
                break;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if ((obj instanceof nzn) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof nzn) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 2:
                if ((obj instanceof nzn) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 3:
                if ((obj instanceof nzn) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 4:
                if ((obj instanceof nzn) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 5:
                if ((obj instanceof nzn) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            default:
                return (obj instanceof nzn) && (obj instanceof i4e) && ((cc1) this.c) == ((i4e) obj).getFunctionDelegate();
        }
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                return (gd8) function1;
            case 1:
                return (qfi) function1;
            case 2:
                return (kpi) function1;
            case 3:
                return (oco) function1;
            case 4:
                return (qfs) function1;
            case 5:
                return (tc00) function1;
            default:
                return (cc1) function1;
        }
    }

    public final int hashCode() {
        switch (this.b) {
            case 0:
                return getFunctionDelegate().hashCode();
            case 1:
                return getFunctionDelegate().hashCode();
            case 2:
                return getFunctionDelegate().hashCode();
            case 3:
                return getFunctionDelegate().hashCode();
            case 4:
                return getFunctionDelegate().hashCode();
            case 5:
                return getFunctionDelegate().hashCode();
            default:
                return ((cc1) this.c).hashCode();
        }
    }
}
