package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qqo {
    public static final qqo c = new qqo(pqo.OVERRIDABLE, "SUCCESS");
    public final pqo a;
    public final String b;

    public qqo(pqo pqoVar, String str) {
        if (pqoVar == null) {
            a(3);
            throw null;
        }
        this.a = pqoVar;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    public static /* synthetic */ void a(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4) ? 3 : 2];
        if (i == 1 || i == 2) {
            objArr[0] = "debugMessage";
        } else if (i == 3) {
            objArr[0] = "success";
        } else if (i != 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
        } else {
            objArr[0] = "debugMessage";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                break;
            case 5:
                objArr[1] = "getResult";
                break;
            case 6:
                objArr[1] = "getDebugMessage";
                break;
            default:
                objArr[1] = "success";
                break;
        }
        if (i == 1) {
            objArr[2] = "incompatible";
        } else if (i == 2) {
            objArr[2] = "conflict";
        } else if (i == 3 || i == 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    public static qqo b(String str) {
        return new qqo(pqo.CONFLICT, str);
    }

    public static qqo d(String str) {
        return new qqo(pqo.INCOMPATIBLE, str);
    }

    public static qqo e() {
        qqo qqoVar = c;
        if (qqoVar != null) {
            return qqoVar;
        }
        a(0);
        throw null;
    }

    public final pqo c() {
        pqo pqoVar = this.a;
        if (pqoVar != null) {
            return pqoVar;
        }
        a(5);
        throw null;
    }

    public final String toString() {
        return this.a + ": " + this.b;
    }
}
