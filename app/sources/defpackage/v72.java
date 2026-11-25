package defpackage;

import android.os.Build;
import android.util.Log;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v72 {
    public final CoroutineContext a;
    public quf b;
    public f910 c;
    public lwo d;
    public final xme e;
    public final rm6 f;
    public final j3h g;
    public volatile boolean h;
    public volatile int i;
    public final e6x j;
    public final g1s k;
    public final m4w l;
    public final /* synthetic */ byte m;
    public final /* synthetic */ Object n;

    public v72(CoroutineContext coroutineContext, p0p p0pVar) {
        lwo lwoVar;
        nso nsoVar;
        coroutineContext.getClass();
        this.a = coroutineContext;
        this.c = new y0p();
        lwo lwoVar2 = lwo.e;
        nso nsoVar2 = p0pVar != null ? (nso) p0pVar.d.invoke() : null;
        if (nsoVar2 != null) {
            lwoVar = new lwo(nsoVar2);
        } else {
            lwoVar = lwo.e;
            lwoVar.getClass();
        }
        this.d = lwoVar;
        xme xmeVar = new xme((byte) 17);
        if (p0pVar != null && (nsoVar = (nso) p0pVar.d.invoke()) != null) {
            xmeVar.D(nsoVar.e, nsoVar.f);
        }
        this.e = xmeVar;
        rm6 rm6Var = new rm6();
        this.f = rm6Var;
        this.g = new j3h(true);
        this.j = al6.O(Boolean.FALSE);
        this.k = (g1s) xmeVar.d;
        this.l = cn1.b(0, 64, im3.DROP_OLDEST);
        ((CopyOnWriteArrayList) rm6Var.c).add(new qyn(this, (byte) 5));
    }

    public final Object a(p0p p0pVar, lwx lwxVar) {
        Object objZ = this.g.z(0, new f4k((Object) this, (Object) p0pVar, (Continuation) null, (byte) 8), lwxVar);
        return objZ == vo6.COROUTINE_SUSPENDED ? objZ : Unit.a;
    }

    public final Object b(int i) {
        Object value;
        Object value2;
        e6x e6xVar = this.j;
        do {
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.TRUE));
        this.h = true;
        this.i = i;
        if (Build.ID != null && Log.isLoggable("Paging", 2)) {
            Log.v("Paging", "Accessing item index[" + i + ']', null);
        }
        quf qufVar = this.b;
        if (qufVar != null) {
            qufVar.d(this.d.a(i));
        }
        Object objB = this.d.b(i);
        e6x e6xVar2 = this.j;
        do {
            value2 = e6xVar2.getValue();
            ((Boolean) value2).getClass();
        } while (!e6xVar2.k(value2, Boolean.FALSE));
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    public final Object c(List list, int i, int i2, boolean z, e1j e1jVar, e1j e1jVar2, quf qufVar, yk6 yk6Var) {
        z0p z0pVar;
        lwo lwoVar;
        quf qufVar2;
        e1j e1jVar3;
        e1j e1jVar4;
        List list2;
        int i3;
        boolean z2;
        quf qufVar3;
        lwo lwoVar2;
        int i4;
        quf qufVar4;
        List list3;
        List list4;
        if (yk6Var instanceof z0p) {
            z0pVar = (z0p) yk6Var;
            int i5 = z0pVar.t;
            if ((i5 & Level.ALL_INT) != 0) {
                z0pVar.t = i5 - Level.ALL_INT;
            } else {
                z0pVar = new z0p(this, yk6Var);
            }
        } else {
            z0pVar = new z0p(this, yk6Var);
        }
        Object obj = z0pVar.r;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i6 = z0pVar.t;
        if (i6 == 0) {
            hzg.W(obj);
            if (z && e1jVar == null) {
                k530.l("Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set.");
                return null;
            }
            this.h = false;
            lwo lwoVar3 = this.d;
            quf qufVar5 = this.b;
            lwo lwoVar4 = new lwo(i, i2, list);
            lwo lwoVar5 = this.d;
            lwoVar5.getClass();
            this.d = lwoVar4;
            this.b = qufVar;
            try {
                tsi u0pVar = new u0p(lwoVar4, lwoVar5);
                z0pVar.h = list;
                z0pVar.i = e1jVar;
                z0pVar.j = e1jVar2;
                z0pVar.k = qufVar;
                z0pVar.l = lwoVar3;
                z0pVar.m = qufVar5;
                z0pVar.n = lwoVar4;
                z0pVar.o = i;
                z0pVar.p = i2;
                z0pVar.q = z;
                z0pVar.t = 1;
                if (d(u0pVar, z0pVar) == obj2) {
                    return obj2;
                }
                e1jVar3 = e1jVar;
                qufVar2 = qufVar5;
                e1jVar4 = e1jVar2;
                list2 = list;
                i3 = i2;
                z2 = z;
                qufVar3 = qufVar;
                lwoVar = lwoVar3;
                lwoVar2 = lwoVar4;
                i4 = i;
            } catch (CancellationException e) {
                e = e;
                lwoVar = lwoVar3;
                qufVar2 = qufVar5;
                this.d = lwoVar;
                this.b = qufVar2;
                throw e;
            }
        } else {
            if (i6 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = z0pVar.q;
            i3 = z0pVar.p;
            i4 = z0pVar.o;
            lwoVar2 = z0pVar.n;
            qufVar2 = z0pVar.m;
            lwoVar = z0pVar.l;
            qufVar3 = z0pVar.k;
            e1jVar4 = z0pVar.j;
            e1jVar3 = z0pVar.i;
            list2 = z0pVar.h;
            try {
                hzg.W(obj);
            } catch (CancellationException e2) {
                e = e2;
                this.d = lwoVar;
                this.b = qufVar2;
                throw e;
            }
        }
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            StringBuilder sb = new StringBuilder("Presenting data (\n                            |   first item: ");
            oo00 oo00Var = (oo00) CollectionsKt.firstOrNull(list2);
            sb.append((oo00Var == null || (list4 = oo00Var.b) == null) ? null : CollectionsKt.firstOrNull(list4));
            sb.append("\n                            |   last item: ");
            oo00 oo00Var2 = (oo00) CollectionsKt.f0(list2);
            sb.append((oo00Var2 == null || (list3 = oo00Var2.b) == null) ? null : CollectionsKt.f0(list3));
            sb.append("\n                            |   placeholdersBefore: ");
            sb.append(i4);
            sb.append("\n                            |   placeholdersAfter: ");
            sb.append(i3);
            sb.append("\n                            |   hintReceiver: ");
            sb.append(qufVar3);
            sb.append("\n                            |   sourceLoadStates: ");
            sb.append(e1jVar3);
            sb.append("\n                        ");
            String string = sb.toString();
            if (e1jVar4 != null) {
                string = string + "|   mediatorLoadStates: " + e1jVar4 + '\n';
            }
            Log.d("Paging", ndx.d(string.concat("|)")), null);
        }
        if (z2) {
            xme xmeVar = this.e;
            e1jVar3.getClass();
            xmeVar.D(e1jVar3, e1jVar4);
        }
        if (lwoVar2.f() == 0 && (qufVar4 = this.b) != null) {
            int i7 = lwoVar2.b / 2;
            qufVar4.d(new zn20(i7, i7, lwoVar2.d(), lwoVar2.e()));
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0206  */
    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:55:0x0119  */
    /* JADX WARN: Code duplicated, block: B:56:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x011f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0164  */
    /* JADX WARN: Code duplicated, block: B:70:0x0170  */
    /* JADX WARN: Code duplicated, block: B:73:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x017d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:82:0x0194  */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object d(tsi tsiVar, yk6 yk6Var) {
        u72 u72Var;
        u0p u0pVar;
        lwo lwoVar;
        lwo lwoVar2;
        yuf yufVar;
        ke9 ke9Var;
        boolean z;
        int iMax;
        int i;
        int iMax2;
        int i2;
        int iF;
        int i3;
        int iF2;
        bg9 bg9Var;
        int i4;
        int i5;
        int i6;
        int iF3;
        int i7;
        int iF4;
        bg9 bg9Var2;
        int i8;
        int i9;
        int iF5;
        lwo lwoVar3;
        int i10;
        int i11;
        int iE;
        int iA;
        int iMin;
        int i12;
        int i13;
        int iMin2;
        int i14;
        int i15;
        int i16;
        boolean z2;
        byte b = this.m;
        Object obj = this.n;
        switch (b) {
            case 0:
                y72 y72Var = (y72) obj;
                yuf yufVar2 = y72Var.b;
                if (yk6Var instanceof u72) {
                    u72Var = (u72) yk6Var;
                    int i17 = u72Var.l;
                    if ((i17 & Level.ALL_INT) != 0) {
                        u72Var.l = i17 - Level.ALL_INT;
                    } else {
                        u72Var = new u72(this, yk6Var);
                    }
                } else {
                    u72Var = new u72(this, yk6Var);
                }
                Object objK0 = u72Var.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i18 = u72Var.l;
                Continuation continuation = null;
                try {
                    if (i18 == 0) {
                        hzg.W(objK0);
                        if (tsiVar instanceof u0p) {
                            u0pVar = (u0p) tsiVar;
                            lwo lwoVar4 = u0pVar.b;
                            lwo lwoVar5 = u0pVar.c;
                            if (lwoVar5.f() == 0) {
                                if (lwoVar4.f() > 0) {
                                    yufVar2.l(0, lwoVar4.f());
                                }
                            } else if (lwoVar4.f() != 0) {
                                y72Var.g.set(lwoVar5);
                                CoroutineContext coroutineContext = y72Var.d;
                                fl flVar = new fl(u0pVar, y72Var, continuation, (byte) 9);
                                u72Var.h = y72Var;
                                u72Var.i = u0pVar;
                                u72Var.l = 1;
                                objK0 = ln1.K0(coroutineContext, flVar, u72Var);
                                if (objK0 == vo6Var) {
                                    return vo6Var;
                                }
                                pdq pdqVar = (pdq) objK0;
                                y72Var.g.set(null);
                                lwoVar = u0pVar.c;
                                lwoVar2 = u0pVar.b;
                                yufVar = y72Var.b;
                                lwoVar.getClass();
                                yufVar.getClass();
                                pdqVar.getClass();
                                ke9Var = pdqVar.a;
                                z = pdqVar.b;
                                if (z) {
                                    ffo ffoVar = new ffo(lwoVar, lwoVar2, yufVar);
                                    ke9Var.b(ffoVar);
                                    iMin = Math.min(lwoVar.c, ffoVar.d);
                                    i12 = lwoVar2.c - ffoVar.d;
                                    if (i12 > 0) {
                                        if (iMin > 0) {
                                            yufVar.o(0, iMin, bg9.PLACEHOLDER_POSITION_CHANGE);
                                        }
                                        yufVar.l(0, i12);
                                    } else if (i12 < 0) {
                                        yufVar.m(0, -i12);
                                        i13 = iMin + i12;
                                        if (i13 > 0) {
                                            yufVar.o(0, i13, bg9.PLACEHOLDER_POSITION_CHANGE);
                                        }
                                    }
                                    ffoVar.d = lwoVar2.c;
                                    iMin2 = Math.min(lwoVar.d, ffoVar.e);
                                    int i19 = lwoVar2.d;
                                    int i20 = ffoVar.e;
                                    i14 = i19 - i20;
                                    i15 = ffoVar.d + ffoVar.f + i20;
                                    i16 = i15 - iMin2;
                                    if (i16 != lwoVar.f() - iMin2) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (i14 > 0) {
                                        yufVar.l(i15, i14);
                                    } else if (i14 < 0) {
                                        yufVar.m(i15 + i14, -i14);
                                        iMin2 += i14;
                                    }
                                    if (iMin2 > 0) {
                                        yufVar.o(i16, iMin2, bg9.PLACEHOLDER_POSITION_CHANGE);
                                    }
                                    ffoVar.e = lwoVar2.d;
                                } else {
                                    iMax = Math.max(lwoVar.c, lwoVar2.c);
                                    int iMin3 = Math.min(lwoVar.c + lwoVar.b, lwoVar2.c + lwoVar2.b);
                                    i = iMin3 - iMax;
                                    if (i > 0) {
                                        yufVar.m(iMax, i);
                                        yufVar.l(iMax, i);
                                    }
                                    int iMin4 = Math.min(iMax, iMin3);
                                    iMax2 = Math.max(iMax, iMin3);
                                    i2 = lwoVar.c;
                                    iF = lwoVar2.f();
                                    if (i2 > iF) {
                                        i2 = iF;
                                    }
                                    i3 = lwoVar.c + lwoVar.b;
                                    iF2 = lwoVar2.f();
                                    if (i3 > iF2) {
                                        i3 = iF2;
                                    }
                                    bg9Var = bg9.ITEM_TO_PLACEHOLDER;
                                    i4 = iMin4 - i2;
                                    if (i4 > 0) {
                                        yufVar.o(i2, i4, bg9Var);
                                    }
                                    i5 = i3 - iMax2;
                                    if (i5 > 0) {
                                        yufVar.o(iMax2, i5, bg9Var);
                                    }
                                    i6 = lwoVar2.c;
                                    iF3 = lwoVar.f();
                                    if (i6 > iF3) {
                                        i6 = iF3;
                                    }
                                    i7 = lwoVar2.c + lwoVar2.b;
                                    iF4 = lwoVar.f();
                                    if (i7 > iF4) {
                                        i7 = iF4;
                                    }
                                    bg9Var2 = bg9.PLACEHOLDER_TO_ITEM;
                                    i8 = iMin4 - i6;
                                    if (i8 > 0) {
                                        yufVar.o(i6, i8, bg9Var2);
                                    }
                                    i9 = i7 - iMax2;
                                    if (i9 > 0) {
                                        yufVar.o(iMax2, i9, bg9Var2);
                                    }
                                    iF5 = lwoVar2.f() - lwoVar.f();
                                    if (iF5 > 0) {
                                        yufVar.l(lwoVar.f(), iF5);
                                    } else if (iF5 < 0) {
                                        yufVar.m(lwoVar.f() + iF5, -iF5);
                                    }
                                }
                                lwoVar3 = u0pVar.c;
                                i10 = y72Var.f;
                                lwoVar3.getClass();
                                if (z) {
                                    i11 = i10 - lwoVar3.c;
                                    int i21 = lwoVar3.b;
                                    if (i11 >= 0) {
                                        iE = ixr.e(i10, ixr.l(0, lwoVar2.f()));
                                    } else {
                                        iE = ixr.e(i10, ixr.l(0, lwoVar2.f()));
                                    }
                                } else {
                                    iE = ixr.e(i10, ixr.l(0, lwoVar2.f()));
                                }
                                y72Var.f = iE;
                                b(iE);
                            } else if (lwoVar5.f() > 0) {
                                yufVar2.m(0, lwoVar5.f());
                            }
                        } else if (tsiVar instanceof t0p) {
                            t0p t0pVar = (t0p) tsiVar;
                            int i22 = t0pVar.d;
                            int size = t0pVar.b.size();
                            int iMin5 = Math.min(i22, size);
                            int i23 = i22 - iMin5;
                            int i24 = size - iMin5;
                            if (iMin5 > 0) {
                                yufVar2.o(i23, iMin5, null);
                            }
                            if (i24 > 0) {
                                yufVar2.l(0, i24);
                            }
                            int i25 = (t0pVar.c - i22) + iMin5;
                            if (i25 > 0) {
                                yufVar2.l(0, i25);
                            } else if (i25 < 0) {
                                yufVar2.m(0, -i25);
                            }
                        } else if (tsiVar instanceof q0p) {
                            q0p q0pVar = (q0p) tsiVar;
                            int i26 = q0pVar.b;
                            int i27 = q0pVar.e;
                            int size2 = q0pVar.c.size();
                            int iMin6 = Math.min(i27, size2);
                            int i28 = size2 - iMin6;
                            int i29 = i26 + iMin6;
                            if (iMin6 > 0) {
                                yufVar2.o(i26, iMin6, null);
                            }
                            if (i28 > 0) {
                                yufVar2.l(i29, i28);
                            }
                            int i30 = q0pVar.d;
                            int i31 = (i30 - i27) + iMin6;
                            int i32 = i26 + size2 + i30;
                            if (i31 > 0) {
                                yufVar2.l(i32 - i31, i31);
                            } else if (i31 < 0) {
                                yufVar2.m(i32, -i31);
                            }
                        } else if (tsiVar instanceof s0p) {
                            s0p s0pVar = (s0p) tsiVar;
                            int i33 = s0pVar.d;
                            int i34 = s0pVar.c;
                            int i35 = (i34 - s0pVar.b) - i33;
                            if (i35 > 0) {
                                yufVar2.l(0, i35);
                            } else if (i35 < 0) {
                                yufVar2.m(0, -i35);
                            }
                            int iMax3 = Math.max(0, i33 + i35);
                            int i36 = i34 - iMax3;
                            if (i36 > 0) {
                                yufVar2.o(iMax3, i36, null);
                            }
                        } else {
                            if (!(tsiVar instanceof r0p)) {
                                k530.a();
                                return null;
                            }
                            r0p r0pVar = (r0p) tsiVar;
                            int i37 = r0pVar.b;
                            int i38 = r0pVar.d;
                            int i39 = r0pVar.e;
                            int i40 = (i38 - r0pVar.c) - i39;
                            int i41 = i37 + i38;
                            if (i40 > 0) {
                                yufVar2.l(i41 - i40, i40);
                            } else if (i40 < 0) {
                                yufVar2.m(i41, -i40);
                            }
                            int iMin7 = (i38 - i39) + (i40 < 0 ? Math.min(i39, -i40) : 0);
                            if (iMin7 > 0) {
                                yufVar2.o(i37, iMin7, null);
                            }
                        }
                    } else {
                        if (i18 != 1) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u0pVar = u72Var.i;
                        y72Var = u72Var.h;
                        hzg.W(objK0);
                        pdq pdqVar2 = (pdq) objK0;
                        y72Var.g.set(null);
                        lwoVar = u0pVar.c;
                        lwoVar2 = u0pVar.b;
                        yufVar = y72Var.b;
                        lwoVar.getClass();
                        yufVar.getClass();
                        pdqVar2.getClass();
                        ke9Var = pdqVar2.a;
                        z = pdqVar2.b;
                        if (z) {
                            ffo ffoVar2 = new ffo(lwoVar, lwoVar2, yufVar);
                            ke9Var.b(ffoVar2);
                            iMin = Math.min(lwoVar.c, ffoVar2.d);
                            i12 = lwoVar2.c - ffoVar2.d;
                            if (i12 > 0) {
                                if (iMin > 0) {
                                    yufVar.o(0, iMin, bg9.PLACEHOLDER_POSITION_CHANGE);
                                }
                                yufVar.l(0, i12);
                            } else if (i12 < 0) {
                                yufVar.m(0, -i12);
                                i13 = iMin + i12;
                                if (i13 > 0) {
                                    yufVar.o(0, i13, bg9.PLACEHOLDER_POSITION_CHANGE);
                                }
                            }
                            ffoVar2.d = lwoVar2.c;
                            iMin2 = Math.min(lwoVar.d, ffoVar2.e);
                            int i110 = lwoVar2.d;
                            int i210 = ffoVar2.e;
                            i14 = i110 - i210;
                            i15 = ffoVar2.d + ffoVar2.f + i210;
                            i16 = i15 - iMin2;
                            if (i16 != lwoVar.f() - iMin2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i14 > 0) {
                                yufVar.l(i15, i14);
                            } else if (i14 < 0) {
                                yufVar.m(i15 + i14, -i14);
                                iMin2 += i14;
                            }
                            if (iMin2 > 0 && z2) {
                                yufVar.o(i16, iMin2, bg9.PLACEHOLDER_POSITION_CHANGE);
                            }
                            ffoVar2.e = lwoVar2.d;
                        } else {
                            iMax = Math.max(lwoVar.c, lwoVar2.c);
                            int iMin8 = Math.min(lwoVar.c + lwoVar.b, lwoVar2.c + lwoVar2.b);
                            i = iMin8 - iMax;
                            if (i > 0) {
                                yufVar.m(iMax, i);
                                yufVar.l(iMax, i);
                            }
                            int iMin9 = Math.min(iMax, iMin8);
                            iMax2 = Math.max(iMax, iMin8);
                            i2 = lwoVar.c;
                            iF = lwoVar2.f();
                            if (i2 > iF) {
                                i2 = iF;
                            }
                            i3 = lwoVar.c + lwoVar.b;
                            iF2 = lwoVar2.f();
                            if (i3 > iF2) {
                                i3 = iF2;
                            }
                            bg9Var = bg9.ITEM_TO_PLACEHOLDER;
                            i4 = iMin9 - i2;
                            if (i4 > 0) {
                                yufVar.o(i2, i4, bg9Var);
                            }
                            i5 = i3 - iMax2;
                            if (i5 > 0) {
                                yufVar.o(iMax2, i5, bg9Var);
                            }
                            i6 = lwoVar2.c;
                            iF3 = lwoVar.f();
                            if (i6 > iF3) {
                                i6 = iF3;
                            }
                            i7 = lwoVar2.c + lwoVar2.b;
                            iF4 = lwoVar.f();
                            if (i7 > iF4) {
                                i7 = iF4;
                            }
                            bg9Var2 = bg9.PLACEHOLDER_TO_ITEM;
                            i8 = iMin9 - i6;
                            if (i8 > 0) {
                                yufVar.o(i6, i8, bg9Var2);
                            }
                            i9 = i7 - iMax2;
                            if (i9 > 0) {
                                yufVar.o(iMax2, i9, bg9Var2);
                            }
                            iF5 = lwoVar2.f() - lwoVar.f();
                            if (iF5 > 0) {
                                yufVar.l(lwoVar.f(), iF5);
                            } else if (iF5 < 0) {
                                yufVar.m(lwoVar.f() + iF5, -iF5);
                            }
                        }
                        lwoVar3 = u0pVar.c;
                        i10 = y72Var.f;
                        lwoVar3.getClass();
                        if (z) {
                            iE = ixr.e(i10, ixr.l(0, lwoVar2.f()));
                        } else {
                            i11 = i10 - lwoVar3.c;
                            int i211 = lwoVar3.b;
                            if (i11 >= 0 || i11 >= i211) {
                                iE = ixr.e(i10, ixr.l(0, lwoVar2.f()));
                            } else {
                                int i42 = 0;
                                while (true) {
                                    if (i42 < 30) {
                                        int i43 = ((i42 / 2) * (i42 % 2 == 1 ? -1 : 1)) + i11;
                                        if (i43 < 0 || i43 >= lwoVar3.b || (iA = ke9Var.a(i43)) == -1) {
                                            i42++;
                                        } else {
                                            iE = lwoVar2.c + iA;
                                        }
                                    } else {
                                        iE = ixr.e(i10, ixr.l(0, lwoVar2.f()));
                                    }
                                }
                            }
                        }
                        y72Var.f = iE;
                        b(iE);
                    }
                    return Unit.a;
                } catch (Throwable th) {
                    y72Var.g.set(null);
                    throw th;
                }
            default:
                m1i m1iVar = (m1i) obj;
                ((nqw) m1iVar.d).setValue(m1iVar.c.g());
                return Unit.a;
        }
    }

    public final void e() {
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            Log.d("Paging", "Refresh signal received", null);
        }
        this.c.b();
    }

    public final void f() {
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            Log.d("Paging", "Retry signal received", null);
        }
        this.c.e();
    }

    public final y3h g() {
        lwo lwoVar = this.d;
        int i = lwoVar.c;
        int i2 = lwoVar.d;
        ArrayList arrayList = lwoVar.a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList2, ((oo00) it.next()).b);
        }
        return new y3h(arrayList2, i, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v72(y72 y72Var, CoroutineContext coroutineContext) {
        this(coroutineContext, (p0p) null);
        this.m = (byte) 0;
        this.n = y72Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v72(m1i m1iVar, CoroutineContext coroutineContext, p0p p0pVar) {
        this(coroutineContext, p0pVar);
        this.m = (byte) 1;
        this.n = m1iVar;
    }
}
