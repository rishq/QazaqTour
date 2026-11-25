package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 extends x9l {
    public final ckl b;
    public final bcj c;
    public final bcj d;
    public final bcj e;

    public l1(fcj fcjVar, ckl cklVar) {
        byte b = 0;
        if (fcjVar == null) {
            p0(0);
            throw null;
        }
        byte b2 = 1;
        if (cklVar == null) {
            p0(1);
            throw null;
        }
        this.b = cklVar;
        this.c = new bcj(fcjVar, new k1(this, b));
        this.d = new bcj(fcjVar, new k1(this, b2));
        this.e = new bcj(fcjVar, new k1(this, (byte) 2));
    }

    public static /* synthetic */ void p0(int i) {
        String str = (i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i == 9 || i == 12 || i == 14 || i == 16) {
            objArr[1] = "getMemberScope";
        } else if (i == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i == 19) {
            objArr[1] = "substitute";
        } else if (i != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6 && i != 9 && i != 12 && i != 14 && i != 16 && i != 17 && i != 19 && i != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.x9l, defpackage.do4
    public final vcw H() {
        vcw vcwVar = (vcw) this.c.invoke();
        if (vcwVar != null) {
            return vcwVar;
        }
        p0(20);
        throw null;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.k(this, obj);
    }

    @Override // defpackage.x9l
    public final kuk R(i410 i410Var) {
        y69.h(w69.c(this));
        kuk kukVarA0 = a0(i410Var, bnh.k);
        if (kukVarA0 != null) {
            return kukVarA0;
        }
        p0(16);
        throw null;
    }

    @Override // defpackage.x9l
    public final e3s f0() {
        e3s e3sVar = (e3s) this.e.invoke();
        if (e3sVar != null) {
            return e3sVar;
        }
        p0(5);
        throw null;
    }

    @Override // defpackage.x9l
    public kuk g0() {
        kuk kukVar = (kuk) this.d.invoke();
        if (kukVar != null) {
            return kukVar;
        }
        p0(4);
        throw null;
    }

    @Override // defpackage.eh8
    public final ckl getName() {
        ckl cklVar = this.b;
        if (cklVar != null) {
            return cklVar;
        }
        p0(2);
        throw null;
    }

    @Override // defpackage.tnx
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public x9l e(m410 m410Var) {
        if (m410Var != null) {
            return m410Var.a.e() ? this : new e2i(this, m410Var);
        }
        p0(18);
        throw null;
    }

    @Override // defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final eh8 q0() {
        return this;
    }

    @Override // defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final do4 q0() {
        return this;
    }
}
