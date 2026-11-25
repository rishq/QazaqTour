package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w07 implements hhm, uo6 {
    public final /* synthetic */ byte b = 0;
    public final e6x c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public Object k;
    public Object l;

    public w07(x7s x7sVar, zt9 zt9Var, ko40 ko40Var, kdw kdwVar, faj fajVar, io6 io6Var) {
        x7sVar.getClass();
        fajVar.getClass();
        io6Var.getClass();
        this.g = x7sVar;
        this.h = zt9Var;
        this.i = ko40Var;
        this.j = fajVar;
        this.k = io6Var;
        this.c = al6.O(m1a.a);
        this.d = cn1.b(1, 1, im3.DROP_OLDEST);
        this.e = al6.O(null);
        this.f = al6.O(null);
        this.l = myh.b(new p37(this, (byte) 16));
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        ArrayList arrayList;
        uoy uoyVarE;
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                e6x e6xVar = (e6x) this.f;
                fhmVar.getClass();
                if (fhmVar instanceof o07) {
                    o07 o07Var = (o07) fhmVar;
                    boolean z = o07Var instanceof d68;
                    e6x e6xVar2 = this.c;
                    if (z) {
                        p0u p0uVar = ((d68) fhmVar).b;
                        do {
                            value5 = e6xVar2.getValue();
                            ArrayList<xz6> arrayList2 = p0uVar.a.b.a;
                            arrayList = new ArrayList(jz4.q(10, arrayList2));
                            for (xz6 xz6Var : arrayList2) {
                                h07 h07Var = (h07) this.g;
                                List list = p0uVar.b;
                                h07Var.getClass();
                                xz6Var.getClass();
                                list.getClass();
                                double d = xz6Var.c;
                                int i = g07.a[h07Var.a.k().ordinal()];
                                if (i == 1) {
                                    DecimalFormat decimalFormat = new DecimalFormat();
                                    decimalFormat.setMinimumFractionDigits(2);
                                    decimalFormat.setMaximumFractionDigits(2);
                                    String str = decimalFormat.format(n3l.j(d));
                                    str.getClass();
                                    uoyVarE = dpy.e(R.string.distance_miles_label, new apy(str));
                                } else if (i != 2) {
                                    k530.a();
                                } else {
                                    DecimalFormat decimalFormat2 = new DecimalFormat();
                                    decimalFormat2.setMinimumFractionDigits(2);
                                    decimalFormat2.setMaximumFractionDigits(2);
                                    String str2 = decimalFormat2.format(n3l.i(d));
                                    str2.getClass();
                                    uoyVarE = dpy.e(R.string.distance_kilometers_label, new apy(str2));
                                }
                                String str3 = xz6Var.b;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                arrayList.add(new f07(uoyVarE, new apy(str3), o2o.E(xz6Var.d, list)));
                            }
                        } while (!e6xVar2.k(value5, new c17(arrayList)));
                    } else if (o07Var == c68.NetworkFailure) {
                        do {
                            value4 = e6xVar2.getValue();
                        } while (!e6xVar2.k(value4, z07.a));
                    } else if (o07Var == c68.GenericError || o07Var == c68.NoRoute || o07Var == c68.FreeUser || o07Var == c68.Disabled) {
                        do {
                            value = e6xVar2.getValue();
                        } while (!e6xVar2.k(value, b17.a));
                    } else if (!o07Var.equals(n07.b)) {
                        if (!o07Var.equals(m07.b)) {
                            k530.a();
                        } else {
                            do {
                                value2 = e6xVar.getValue();
                                ((Boolean) value2).getClass();
                            } while (!e6xVar.k(value2, Boolean.FALSE));
                        }
                    } else if (Intrinsics.f((Boolean) this.l, Boolean.TRUE) || ((Boolean) ((r110) this.i).o.b.getValue()).booleanValue()) {
                        do {
                            value3 = e6xVar.getValue();
                            ((Boolean) value3).getClass();
                        } while (!e6xVar.k(value3, Boolean.TRUE));
                    } else if (Intrinsics.f((Boolean) this.l, Boolean.FALSE)) {
                        ((m4w) obj).a(k07.a);
                    }
                }
                break;
            case 1:
                fhmVar.getClass();
                if (fhmVar instanceof g68) {
                    ((m4w) obj).a(((g68) fhmVar).b);
                } else if (fhmVar instanceof q3u) {
                    ((e6x) this.e).l(((q3u) fhmVar).b);
                }
                break;
            default:
                fhmVar.getClass();
                if (fhmVar instanceof qkm) {
                    ukm ukmVar = ((qkm) fhmVar).b;
                    tkm tkmVar = ukmVar instanceof tkm ? (tkm) ukmVar : null;
                    if (tkmVar != null) {
                        t60 t60Var = tkmVar.a;
                        Boolean bool = tkmVar.c;
                        if (t60Var != null && bool != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            y1x y1xVar = (y1x) this.l;
                            if (y1xVar == null || !y1xVar.isActive()) {
                                mr4 mr4Var = (mr4) this.k;
                                this.l = mr4Var != null ? ln1.f0(mr4Var, null, null, new ra00(this, t60Var, zBooleanValue, null), 3) : null;
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public vo6 a(yk6 yk6Var) {
        f1a f1aVar;
        if (yk6Var instanceof f1a) {
            f1aVar = (f1a) yk6Var;
            int i = f1aVar.j;
            if ((i & Level.ALL_INT) != 0) {
                f1aVar.j = i - Level.ALL_INT;
            } else {
                f1aVar = new f1a(this, yk6Var);
            }
        } else {
            f1aVar = new f1a(this, yk6Var);
        }
        Object obj = f1aVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f1aVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            e6x e6xVar = (e6x) this.e;
            t36 t36Var = new t36(this, continuation, (byte) 23);
            e6xVar.getClass();
            f1aVar.j = 1;
            if (uq50.r(e6xVar, t36Var, f1aVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        k530.f("SharedFlow never completes, this call should never return.");
        return null;
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        byte b = 3;
        switch (this.b) {
            case 0:
                ln1.f0(mr4Var, null, null, new v07(this, continuation, (byte) 1), 3);
                break;
            case 1:
                ln1.f0(mr4Var, null, null, new mf9(this, continuation, b), 3);
                break;
            default:
                this.k = mr4Var;
                break;
        }
    }

    public w07(h07 h07Var, yif yifVar, r110 r110Var) {
        h07Var.getClass();
        yifVar.getClass();
        r110Var.getClass();
        this.g = h07Var;
        this.h = yifVar;
        this.i = r110Var;
        e6x e6xVarO = al6.O(a17.a);
        this.c = e6xVarO;
        this.e = e6xVarO;
        e6x e6xVarO2 = al6.O(Boolean.FALSE);
        this.f = e6xVarO2;
        this.j = e6xVarO2;
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.d = m4wVarC;
        this.k = oo3.r(m4wVarC);
    }

    public w07(o9w o9wVar, yif yifVar, dz2 dz2Var, phm phmVar, xib xibVar, zt9 zt9Var) {
        yifVar.getClass();
        this.g = o9wVar;
        this.h = yifVar;
        this.i = dz2Var;
        this.e = phmVar;
        this.f = xibVar;
        this.j = zt9Var;
        e6x e6xVarO = al6.O(oa00.a);
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
    }
}
