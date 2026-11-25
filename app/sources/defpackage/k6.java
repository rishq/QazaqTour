package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class k6 extends hh8 implements t310 {
    public final sc20 g;
    public final boolean h;
    public final int i;
    public final bcj j;
    public final bcj k;
    public final fcj l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(int i, zg1 zg1Var, eh8 eh8Var, fcj fcjVar, ckl cklVar, sc20 sc20Var, boolean z) {
        super(eh8Var, zg1Var, cklVar, ysw.P0);
        byte b = 0;
        if (fcjVar == null) {
            g0(0);
            throw null;
        }
        byte b2 = 1;
        if (eh8Var == null) {
            g0(1);
            throw null;
        }
        if (zg1Var == null) {
            g0(2);
            throw null;
        }
        if (cklVar == null) {
            g0(3);
            throw null;
        }
        if (sc20Var == null) {
            g0(4);
            throw null;
        }
        this.g = sc20Var;
        this.h = z;
        this.i = i;
        this.j = new bcj(fcjVar, new i6(this, fcjVar, b));
        this.k = new bcj(fcjVar, new i6(this, cklVar, b2));
        this.l = fcjVar;
    }

    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i2 = 2;
                break;
            case 12:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.t310
    public final fcj B() {
        fcj fcjVar = this.l;
        if (fcjVar != null) {
            return fcjVar;
        }
        g0(14);
        throw null;
    }

    @Override // defpackage.t310
    public final boolean G() {
        return false;
    }

    @Override // defpackage.do4
    public final vcw H() {
        vcw vcwVar = (vcw) this.k.invoke();
        if (vcwVar != null) {
            return vcwVar;
        }
        g0(10);
        throw null;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.p(this, obj);
    }

    @Override // defpackage.t310, defpackage.do4
    public final y210 f() {
        y210 y210Var = (y210) this.j.invoke();
        if (y210Var != null) {
            return y210Var;
        }
        g0(9);
        throw null;
    }

    @Override // defpackage.t310
    public final int getIndex() {
        return this.i;
    }

    @Override // defpackage.t310
    public final List getUpperBounds() {
        List listC = ((j6) f()).c();
        if (listC != null) {
            return listC;
        }
        g0(8);
        throw null;
    }

    @Override // defpackage.t310
    public final boolean p() {
        return this.h;
    }

    public List r0(List list) {
        if (list == null) {
            g0(12);
            throw null;
        }
        if (list != null) {
            return list;
        }
        g0(13);
        throw null;
    }

    @Override // defpackage.t310
    public final sc20 s() {
        sc20 sc20Var = this.g;
        if (sc20Var != null) {
            return sc20Var;
        }
        g0(7);
        throw null;
    }

    public abstract List s0();

    @Override // defpackage.hh8, defpackage.fh8, defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final eh8 q0() {
        return this;
    }

    @Override // defpackage.hh8, defpackage.fh8, defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final t310 q0() {
        return this;
    }

    @Override // defpackage.hh8, defpackage.fh8, defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final do4 q0() {
        return this;
    }

    @Override // defpackage.hh8
    public final gh8 q0() {
        return this;
    }
}
