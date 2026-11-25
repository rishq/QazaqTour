package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xxk extends aij {
    public final jyk b;

    public xxk(jyk jykVar) {
        jykVar.getClass();
        this.b = jykVar;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        yc0 yc0Var;
        ed0 ed0Var = cykVar.o;
        jyk jykVar = this.b;
        jykVar.getClass();
        switch (kyk.a[jykVar.ordinal()]) {
            case 1:
                yc0Var = yc0.ActivityCardCta;
                break;
            case 2:
                yc0Var = yc0.ActivityDetailsRecapCta;
                break;
            case 3:
                yc0Var = yc0.PostActivityToast;
                break;
            case 4:
                yc0Var = yc0.PushNotification;
                break;
            case 5:
                yc0Var = yc0.SharePageReplayButton;
                break;
            case 6:
                yc0Var = yc0.Unknown;
                break;
            default:
                k530.a();
                return null;
        }
        return new rj(ed0Var, yc0Var, cykVar.k, cykVar.a, cykVar.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xxk) && this.b == ((xxk) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ActivityRecapTapped(entryPoint=" + this.b + ")";
    }
}
