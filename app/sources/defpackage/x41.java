package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x41 implements ho8, View.OnAttachStateChangeListener {
    public final a41 b;
    public final ha c;
    public qa6 d;
    public final ArrayList e = new ArrayList();
    public q41 f = q41.SHOW_ORIGINAL;
    public boolean g = true;
    public final sm3 h = ut3.I(1, null, null, 6);
    public jgl i;
    public long j;
    public final jgl k;
    public div l;
    public boolean m;
    public final a7 n;

    public x41(a41 a41Var, ha haVar) {
        this.b = a41Var;
        this.c = haVar;
        new Handler(Looper.getMainLooper());
        jgl jglVar = lug.a;
        jglVar.getClass();
        this.i = jglVar;
        this.k = new jgl();
        this.l = new div(a41Var.getSemanticsOwner().a(), jglVar);
        this.n = new a7(this, (byte) 3);
    }

    public static void j(x41 x41Var, LongSparseArray longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (Intrinsics.f(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            t41.c(x41Var, longSparseArray);
        } else {
            x41Var.b.post(new s41(x41Var, longSparseArray, (byte) 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (defpackage.cn1.I(100, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.yk6 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.v41
            if (r0 == 0) goto L13
            r0 = r9
            v41 r0 = (defpackage.v41) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            v41 r0 = new v41
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2d
            lm3 r2 = r0.h
            defpackage.hzg.W(r9)
        L2b:
            r9 = r2
            goto L44
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L34:
            lm3 r2 = r0.h
            defpackage.hzg.W(r9)
            goto L52
        L3a:
            defpackage.hzg.W(r9)
            lm3 r9 = new lm3
            sm3 r2 = r8.h
            r9.<init>(r2)
        L44:
            r0.h = r9
            r0.k = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L4f
            goto L85
        L4f:
            r7 = r2
            r2 = r9
            r9 = r7
        L52:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L86
            r2.c()
            boolean r9 = r8.e()
            if (r9 == 0) goto L66
            r8.f()
        L66:
            a41 r9 = r8.b
            android.os.Handler r9 = r9.getHandler()
            boolean r5 = r8.m
            if (r5 != 0) goto L79
            if (r9 == 0) goto L79
            r8.m = r4
            a7 r5 = r8.n
            r9.post(r5)
        L79:
            r0.h = r2
            r0.k = r3
            r5 = 100
            java.lang.Object r9 = defpackage.cn1.I(r5, r0)
            if (r9 != r1) goto L2b
        L85:
            return r1
        L86:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x41.a(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0173 A[EDGE_INSN: B:105:0x0173->B:80:0x0173 BREAK  A[LOOP:4: B:48:0x00e9->B:79:0x016c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb A[LOOP:2: B:21:0x006f->B:42:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x016c A[LOOP:4: B:48:0x00e9->B:79:0x016c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x00d4 A[EDGE_INSN: B:99:0x00d4->B:44:0x00d4 BREAK  A[LOOP:2: B:21:0x006f->B:42:0x00cb], SYNTHETIC] */
    public final void b(kug kugVar) {
        int[] iArr;
        int[] iArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        kug kugVar2 = kugVar;
        int[] iArr3 = kugVar2.b;
        long[] jArr = kugVar2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j5 = jArr[i3];
            char c2 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j5 & 255) < 128) {
                        int i7 = iArr3[(i3 << 3) + i6];
                        c = c2;
                        div divVar = (div) this.k.b(i7);
                        eiv eivVar = (eiv) kugVar2.b(i7);
                        civ civVar = eivVar != null ? eivVar.a : null;
                        if (civVar == null) {
                            throw u.y("no value for specified key");
                        }
                        j2 = j6;
                        int i8 = civVar.f;
                        nhl nhlVar = civVar.d.b;
                        if (divVar == null) {
                            Object[] objArr = nhlVar.b;
                            long[] jArr2 = nhlVar.a;
                            int length2 = jArr2.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i9 = i4;
                                int i10 = 0;
                                while (true) {
                                    long j7 = jArr2[i10];
                                    j = j5;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j7 & 255) < 128) {
                                                j4 = j7;
                                                liv livVar = (liv) objArr[(i10 << 3) + i12];
                                                liv livVar2 = hiv.C;
                                                if (Intrinsics.f(livVar, livVar2)) {
                                                    Object objG = nhlVar.g(livVar2);
                                                    if (objG == null) {
                                                        objG = null;
                                                    }
                                                    List list = (List) objG;
                                                    l(i8, String.valueOf(list != null ? (vf1) CollectionsKt.firstOrNull(list) : null));
                                                }
                                            } else {
                                                j4 = j7;
                                            }
                                            j7 = j4 >> i9;
                                        }
                                        if (i11 != i9) {
                                            break;
                                        }
                                        if (i10 != length2) {
                                            break;
                                        }
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    } else if (i10 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    }
                                }
                            } else {
                                j = j5;
                            }
                        } else {
                            iArr2 = iArr3;
                            j = j5;
                            Object[] objArr2 = nhlVar.b;
                            long[] jArr3 = nhlVar.a;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                long[] jArr4 = jArr3;
                                int i13 = 0;
                                while (true) {
                                    long j8 = jArr4[i13];
                                    long[] jArr5 = jArr4;
                                    i = i6;
                                    if ((((~j8) << c) & j8 & j2) != j2) {
                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                        int i15 = 0;
                                        while (i15 < i14) {
                                            if ((j8 & 255) < 128) {
                                                j3 = j8;
                                                liv livVar3 = (liv) objArr2[(i13 << 3) + i15];
                                                liv livVar4 = hiv.C;
                                                if (Intrinsics.f(livVar3, livVar4)) {
                                                    Object objG2 = divVar.a.b.g(livVar4);
                                                    if (objG2 == null) {
                                                        objG2 = null;
                                                    }
                                                    List list2 = (List) objG2;
                                                    vf1 vf1Var = list2 != null ? (vf1) CollectionsKt.firstOrNull(list2) : null;
                                                    Object objG3 = nhlVar.g(livVar4);
                                                    if (objG3 == null) {
                                                        objG3 = null;
                                                    }
                                                    List list3 = (List) objG3;
                                                    vf1 vf1Var2 = list3 != null ? (vf1) CollectionsKt.firstOrNull(list3) : null;
                                                    if (!Intrinsics.f(vf1Var, vf1Var2)) {
                                                        l(i8, String.valueOf(vf1Var2));
                                                    }
                                                }
                                            } else {
                                                j3 = j8;
                                            }
                                            i15++;
                                            j8 = j3 >> 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                        if (i13 != length3) {
                                            break;
                                        }
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    } else if (i13 != length3) {
                                        break;
                                        break;
                                    } else {
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    }
                                }
                            }
                            i2 = 8;
                        }
                        i = i6;
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        j = j5;
                        c = c2;
                        j2 = j6;
                        i = i6;
                        i2 = i4;
                    }
                    j5 = j >> i2;
                    i6 = i + 1;
                    i4 = i2;
                    c2 = c;
                    j6 = j2;
                    iArr3 = iArr2;
                    kugVar2 = kugVar;
                }
                iArr = iArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                iArr = iArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            kugVar2 = kugVar;
            iArr3 = iArr;
        }
    }

    public final void c(civ civVar, Function2 function2) {
        civVar.getClass();
        List listJ = civ.j(4, civVar);
        int size = listJ.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listJ.get(i2);
            if (d().a(((civ) obj).f)) {
                function2.invoke(Integer.valueOf(i), obj);
                i++;
            }
        }
    }

    public final kug d() {
        if (this.g) {
            this.g = false;
            this.i = b0f.n(this.b.getSemanticsOwner(), qa0.n);
            this.j = System.currentTimeMillis();
        }
        return this.i;
    }

    public final boolean e() {
        return this.d != null;
    }

    public final void f() {
        qa6 qa6Var = this.d;
        if (qa6Var != null && Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ma6 ma6Var = (ma6) arrayList.get(i);
                int i2 = u41.a[ma6Var.c.ordinal()];
                if (i2 == 1) {
                    fe20 fe20Var = ma6Var.d;
                    if (fe20Var != null) {
                        ((pa6) qa6Var).d((ViewStructure) fe20Var.c);
                    }
                } else {
                    if (i2 != 2) {
                        k530.a();
                        return;
                    }
                    pa6 pa6Var = (pa6) qa6Var;
                    AutofillId autofillIdB = pa6Var.b(ma6Var.a);
                    if (autofillIdB != null) {
                        pa6Var.e(autofillIdB);
                    }
                }
            }
            ((pa6) qa6Var).a();
            arrayList.clear();
        }
    }

    public final void g(long[] jArr, Consumer consumer) {
        t41.n(this, jArr, consumer);
    }

    public final void h() {
        this.g = true;
        if (e()) {
            this.h.mo44trySendJP2dKIU(Unit.a);
        }
    }

    public final void i() {
        this.g = true;
        Handler handler = this.b.getHandler();
        if (!e() || this.m || handler == null) {
            return;
        }
        this.m = true;
        handler.post(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(civ civVar, div divVar) {
        c(civVar, new w41(divVar, this, 0 == true ? 1 : 0));
        List listJ = civ.j(4, civVar);
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            civ civVar2 = (civ) listJ.get(i);
            kug kugVarD = d();
            int i2 = civVar2.f;
            if (kugVarD.a(i2)) {
                jgl jglVar = this.k;
                if (jglVar.a(i2)) {
                    Object objB = jglVar.b(i2);
                    if (objB == null) {
                        throw u.y("node not present in pruned tree before this change");
                    }
                    k(civVar2, (div) objB);
                } else {
                    continue;
                }
            }
        }
    }

    public final void l(int i, String str) {
        qa6 qa6Var;
        if (Build.VERSION.SDK_INT >= 29 && (qa6Var = this.d) != null) {
            pa6 pa6Var = (pa6) qa6Var;
            AutofillId autofillIdB = pa6Var.b(i);
            if (autofillIdB == null) {
                throw u.y("Invalid content capture ID");
            }
            pa6Var.f(autofillIdB, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0095 A[PHI: r1
  0x0095: PHI (r1v10 android.view.autofill.AutofillId) = (r1v9 android.view.autofill.AutofillId), (r1v23 android.view.autofill.AutofillId) binds: [B:39:0x0086, B:41:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x010a  */
    /* JADX WARN: Code duplicated, block: B:75:0x010f  */
    /* JADX WARN: Code duplicated, block: B:78:0x011f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124  */
    /* JADX WARN: Code duplicated, block: B:84:0x0133  */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:95:0x016b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0173  */
    /* JADX WARN: Code duplicated, block: B:99:0x0176  */
    public final void m(int i, civ civVar) {
        Function1 function1;
        fe20 fe20VarC;
        ViewStructure viewStructure;
        whv whvVar;
        liv livVar;
        nhl nhlVar;
        Bundle extras;
        Object objG;
        String str;
        Object objG2;
        Object objG3;
        List list;
        Object objG4;
        vf1 vf1Var;
        Object objG5;
        List list2;
        Object objG6;
        put putVar;
        eny enyVarO;
        w4n w4nVarD;
        zis zisVarA;
        fe20 fe20Var;
        w4n w4nVar;
        String strZ;
        Function1 function2;
        if (e()) {
            nhl nhlVar2 = civVar.d.b;
            Object objG7 = nhlVar2.g(hiv.E);
            if (objG7 == null) {
                objG7 = null;
            }
            Boolean bool = (Boolean) objG7;
            if (this.f == q41.SHOW_ORIGINAL && Intrinsics.f(bool, Boolean.TRUE)) {
                Object objG8 = nhlVar2.g(vhv.m);
                if (objG8 == null) {
                    objG8 = null;
                }
                j7 j7Var = (j7) objG8;
                if (j7Var != null && (function2 = (Function1) j7Var.b) != null) {
                }
            } else if (this.f == q41.SHOW_TRANSLATED && Intrinsics.f(bool, Boolean.FALSE)) {
                Object objG9 = nhlVar2.g(vhv.m);
                if (objG9 == null) {
                    objG9 = null;
                }
                j7 j7Var2 = (j7) objG9;
                if (j7Var2 != null && (function1 = (Function1) j7Var2.b) != null) {
                }
            }
            int i2 = civVar.f;
            qa6 qa6Var = this.d;
            if (qa6Var != null && Build.VERSION.SDK_INT >= 29) {
                AutofillId autofillId = this.b.getAutofillId();
                civ civVarL = civVar.l();
                int i3 = civVar.f;
                if (civVarL != null) {
                    autofillId = ((pa6) qa6Var).b(civVarL.f);
                    if (autofillId == null) {
                        fe20Var = null;
                    } else {
                        fe20VarC = ((pa6) qa6Var).c(autofillId, i3);
                        if (fe20VarC == null) {
                            fe20Var = null;
                        } else {
                            viewStructure = (ViewStructure) fe20VarC.c;
                            whvVar = civVar.d;
                            livVar = hiv.L;
                            nhlVar = whvVar.b;
                            if (nhlVar.c(livVar)) {
                                fe20Var = null;
                            } else {
                                extras = viewStructure.getExtras();
                                if (extras != null) {
                                    extras.putLong("android.view.contentcapture.EventTimestamp", this.j);
                                    extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                                }
                                objG = nhlVar.g(hiv.A);
                                if (objG == null) {
                                    objG = null;
                                }
                                str = (String) objG;
                                if (str != null) {
                                    viewStructure.setId(i3, null, null, str);
                                }
                                objG2 = nhlVar.g(hiv.n);
                                if (objG2 == null) {
                                    objG2 = null;
                                }
                                if (((Boolean) objG2) != null) {
                                    viewStructure.setClassName("android.widget.ViewGroup");
                                }
                                objG3 = nhlVar.g(hiv.C);
                                if (objG3 == null) {
                                    objG3 = null;
                                }
                                list = (List) objG3;
                                if (list != null) {
                                    viewStructure.setClassName("android.widget.TextView");
                                    viewStructure.setText(ioi.b(62, "\n", list, null));
                                }
                                objG4 = nhlVar.g(hiv.G);
                                if (objG4 == null) {
                                    objG4 = null;
                                }
                                vf1Var = (vf1) objG4;
                                if (vf1Var != null) {
                                    viewStructure.setClassName("android.widget.EditText");
                                    viewStructure.setText(vf1Var);
                                }
                                objG5 = nhlVar.g(hiv.a);
                                if (objG5 == null) {
                                    objG5 = null;
                                }
                                list2 = (List) objG5;
                                if (list2 != null) {
                                    viewStructure.setContentDescription(ioi.b(62, "\n", list2, null));
                                }
                                objG6 = nhlVar.g(hiv.z);
                                if (objG6 == null) {
                                    objG6 = null;
                                }
                                putVar = (put) objG6;
                                if (putVar != null && (strZ = qri.Z(putVar.a)) != null) {
                                    viewStructure.setClassName(strZ);
                                }
                                enyVarO = qri.O(whvVar);
                                if (enyVarO != null) {
                                    dny dnyVar = enyVarO.a;
                                    ioy ioyVar = dnyVar.b;
                                    j39 j39Var = dnyVar.g;
                                    viewStructure.setTextStyle(j39Var.u0() * j39Var.b() * qoy.c(ioyVar.a.b), 0, 0, 0);
                                }
                                w4nVarD = civVar.d();
                                if (w4nVarD == null) {
                                    zisVarA = zis.e;
                                } else {
                                    w4nVar = w4nVarD.i1().o ? w4nVarD : null;
                                    if (w4nVar != null) {
                                        zisVarA = civVar.a(w4nVar);
                                    } else {
                                        zisVarA = zis.e;
                                    }
                                }
                                float f = zisVarA.a;
                                float f2 = zisVarA.b;
                                viewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (zisVarA.c - f), (int) (zisVarA.d - f2));
                                fe20Var = fe20VarC;
                            }
                        }
                    }
                } else {
                    fe20VarC = ((pa6) qa6Var).c(autofillId, i3);
                    if (fe20VarC == null) {
                        fe20Var = null;
                    } else {
                        viewStructure = (ViewStructure) fe20VarC.c;
                        whvVar = civVar.d;
                        livVar = hiv.L;
                        nhlVar = whvVar.b;
                        if (nhlVar.c(livVar)) {
                            fe20Var = null;
                        } else {
                            extras = viewStructure.getExtras();
                            if (extras != null) {
                                extras.putLong("android.view.contentcapture.EventTimestamp", this.j);
                                extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                            }
                            objG = nhlVar.g(hiv.A);
                            if (objG == null) {
                                objG = null;
                            }
                            str = (String) objG;
                            if (str != null) {
                                viewStructure.setId(i3, null, null, str);
                            }
                            objG2 = nhlVar.g(hiv.n);
                            if (objG2 == null) {
                                objG2 = null;
                            }
                            if (((Boolean) objG2) != null) {
                                viewStructure.setClassName("android.widget.ViewGroup");
                            }
                            objG3 = nhlVar.g(hiv.C);
                            if (objG3 == null) {
                                objG3 = null;
                            }
                            list = (List) objG3;
                            if (list != null) {
                                viewStructure.setClassName("android.widget.TextView");
                                viewStructure.setText(ioi.b(62, "\n", list, null));
                            }
                            objG4 = nhlVar.g(hiv.G);
                            if (objG4 == null) {
                                objG4 = null;
                            }
                            vf1Var = (vf1) objG4;
                            if (vf1Var != null) {
                                viewStructure.setClassName("android.widget.EditText");
                                viewStructure.setText(vf1Var);
                            }
                            objG5 = nhlVar.g(hiv.a);
                            if (objG5 == null) {
                                objG5 = null;
                            }
                            list2 = (List) objG5;
                            if (list2 != null) {
                                viewStructure.setContentDescription(ioi.b(62, "\n", list2, null));
                            }
                            objG6 = nhlVar.g(hiv.z);
                            if (objG6 == null) {
                                objG6 = null;
                            }
                            putVar = (put) objG6;
                            if (putVar != null) {
                                viewStructure.setClassName(strZ);
                            }
                            enyVarO = qri.O(whvVar);
                            if (enyVarO != null) {
                                dny dnyVar2 = enyVarO.a;
                                ioy ioyVar2 = dnyVar2.b;
                                j39 j39Var2 = dnyVar2.g;
                                viewStructure.setTextStyle(j39Var2.u0() * j39Var2.b() * qoy.c(ioyVar2.a.b), 0, 0, 0);
                            }
                            w4nVarD = civVar.d();
                            if (w4nVarD == null) {
                                zisVarA = zis.e;
                            } else {
                                if (w4nVarD.i1().o) {
                                }
                                if (w4nVar != null) {
                                    zisVarA = civVar.a(w4nVar);
                                } else {
                                    zisVarA = zis.e;
                                }
                            }
                            float f3 = zisVarA.a;
                            float f4 = zisVarA.b;
                            viewStructure.setDimens((int) f3, (int) f4, 0, 0, (int) (zisVarA.c - f3), (int) (zisVarA.d - f4));
                            fe20Var = fe20VarC;
                        }
                    }
                }
            } else {
                fe20Var = null;
            }
            if (fe20Var != null) {
                this.e.add(new ma6(i2, this.j, na6.VIEW_APPEAR, fe20Var));
            }
            c(civVar, new a2(this, (byte) 1));
        }
    }

    public final void n(civ civVar) {
        if (e()) {
            this.e.add(new ma6(civVar.f, this.j, na6.VIEW_DISAPPEAR, null));
            List listJ = civ.j(4, civVar);
            int size = listJ.size();
            for (int i = 0; i < size; i++) {
                n((civ) listJ.get(i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    public final void o() {
        jgl jglVar = this.k;
        jglVar.c();
        kug kugVarD = d();
        int[] iArr = kugVarD.b;
        Object[] objArr = kugVarD.c;
        long[] jArr = kugVarD.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            jglVar.i(iArr[i4], new div(((eiv) objArr[i4]).a, d()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.l = new div(this.b.getSemanticsOwner().a(), d());
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        this.d = (qa6) this.c.invoke();
        m(-1, this.b.getSemanticsOwner().a());
        f();
    }

    @Override // defpackage.ho8
    public final void onStop(l8i l8iVar) {
        n(this.b.getSemanticsOwner().a());
        f();
        this.d = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.b.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.n);
        this.d = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
