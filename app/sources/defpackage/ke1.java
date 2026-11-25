package defpackage;

import android.os.SystemClock;
import android.view.Choreographer;
import com.google.android.filament.Renderer;
import com.google.android.filament.SwapChain;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ke1 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ke1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0150  */
    /* JADX WARN: Code duplicated, block: B:45:0x0168  */
    /* JADX WARN: Code duplicated, block: B:47:0x0174  */
    /* JADX WARN: Code duplicated, block: B:50:0x0190  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x01de  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x021a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0220  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [aq00, lp00] */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j2;
        long j3;
        float f;
        ozw ozwVar;
        float f2;
        float f3;
        ozw ozwVar2;
        boolean z;
        ArrayList arrayList;
        ThreadLocal threadLocal;
        le1 le1Var;
        ArrayList arrayList2;
        int iIndexOf;
        int i;
        ?? r6;
        long j4;
        long j5;
        int i2;
        int size;
        long j6;
        long j7;
        int i3;
        nzw nzwVar;
        float f4;
        fp00 fp00Var;
        ?? r14;
        vaz vazVar;
        lp00 lp00Var;
        Runnable runnable;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                le1 le1Var2 = (le1) ((mpd) ((pl40) obj).c).c;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList3 = le1Var2.b;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                boolean z2 = false;
                int i4 = 0;
                while (i4 < arrayList3.size()) {
                    nzw nzwVar2 = (nzw) arrayList3.get(i4);
                    if (nzwVar2 == null) {
                        j4 = jUptimeMillis;
                        j5 = jUptimeMillis2;
                        i2 = i4;
                    } else {
                        obw obwVar = le1Var2.a;
                        Long l = (Long) obwVar.get(nzwVar2);
                        if (l == null) {
                            j2 = nzwVar2.h;
                            if (j2 == 0) {
                                nzwVar2.h = jUptimeMillis;
                                nzwVar2.b(nzwVar2.b);
                            } else {
                                j3 = jUptimeMillis - j2;
                                nzwVar2.h = jUptimeMillis;
                                f = nzwVar2.m;
                                ozwVar = nzwVar2.l;
                                if (f != Float.MAX_VALUE) {
                                    double d = ozwVar.i;
                                    long j8 = j3 / 2;
                                    i62 i62VarA = ozwVar.a(j8, nzwVar2.b, nzwVar2.a);
                                    ozw ozwVar3 = nzwVar2.l;
                                    ozwVar3.i = nzwVar2.m;
                                    nzwVar2.m = Float.MAX_VALUE;
                                    i62 i62VarA2 = ozwVar3.a(j8, i62VarA.b, i62VarA.c);
                                    f2 = i62VarA2.b;
                                    nzwVar2.b = f2;
                                    nzwVar2.a = i62VarA2.c;
                                } else {
                                    i62 i62VarA3 = ozwVar.a(j3, nzwVar2.b, nzwVar2.a);
                                    f2 = i62VarA3.b;
                                    nzwVar2.b = f2;
                                    nzwVar2.a = i62VarA3.c;
                                }
                                float fMax = Math.max(f2, nzwVar2.g);
                                nzwVar2.b = fMax;
                                float fMin = Math.min(fMax, nzwVar2.f);
                                nzwVar2.b = fMin;
                                f3 = nzwVar2.a;
                                ozwVar2 = nzwVar2.l;
                                ozwVar2.getClass();
                                if (Math.abs(f3) < ozwVar2.e) {
                                    z = z2 ? 1 : 0;
                                } else {
                                    z = z2 ? 1 : 0;
                                }
                                float fMin2 = Math.min(nzwVar2.b, nzwVar2.f);
                                nzwVar2.b = fMin2;
                                float fMax2 = Math.max(fMin2, nzwVar2.g);
                                nzwVar2.b = fMax2;
                                nzwVar2.b(fMax2);
                                if (z) {
                                    arrayList = nzwVar2.j;
                                    nzwVar2.e = z2;
                                    threadLocal = le1.f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new le1());
                                    }
                                    le1Var = (le1) threadLocal.get();
                                    le1Var.a.remove(nzwVar2);
                                    arrayList2 = le1Var.b;
                                    iIndexOf = arrayList2.indexOf(nzwVar2);
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        le1Var.e = true;
                                    }
                                    nzwVar2.h = 0L;
                                    nzwVar2.c = z2;
                                    i = z2 ? 1 : 0;
                                    r6 = z2;
                                    while (i < arrayList.size()) {
                                        if (arrayList.get(i) != null) {
                                            ep00 ep00Var = (ep00) arrayList.get(i);
                                            f4 = nzwVar2.b;
                                            fp00Var = ep00Var.a;
                                            r14 = fp00Var.h;
                                            vazVar = vaz.d;
                                            if (f4 < 1.0f) {
                                                j6 = jUptimeMillis;
                                                long j9 = r14.z;
                                                lp00 lp00VarQ = r14.Q(r6);
                                                lp00Var = lp00VarQ.t;
                                                lp00VarQ.t = null;
                                                j7 = jUptimeMillis2;
                                                i3 = i4;
                                                nzwVar = nzwVar2;
                                                r14.G(-1L, fp00Var.a);
                                                r14.G(j9, -1L);
                                                fp00Var.a = j9;
                                                runnable = fp00Var.g;
                                                if (runnable != null) {
                                                    runnable.run();
                                                }
                                                r14.v.clear();
                                                if (lp00Var != null) {
                                                    lp00Var.z(lp00Var, vazVar, true);
                                                }
                                            } else {
                                                j6 = jUptimeMillis;
                                                j7 = jUptimeMillis2;
                                                i3 = i4;
                                                nzwVar = nzwVar2;
                                                r14.z(r14, vazVar, r6);
                                            }
                                            i++;
                                            jUptimeMillis = j6;
                                            i4 = i3;
                                            jUptimeMillis2 = j7;
                                            nzwVar2 = nzwVar;
                                            r6 = 0;
                                        } else {
                                            j6 = jUptimeMillis;
                                            j7 = jUptimeMillis2;
                                            i3 = i4;
                                            nzwVar = nzwVar2;
                                        }
                                        i++;
                                        jUptimeMillis = j6;
                                        i4 = i3;
                                        jUptimeMillis2 = j7;
                                        nzwVar2 = nzwVar;
                                        r6 = 0;
                                    }
                                    j4 = jUptimeMillis;
                                    j5 = jUptimeMillis2;
                                    i2 = i4;
                                    for (size = arrayList.size() - 1; size >= 0; size--) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                }
                            }
                            j4 = jUptimeMillis;
                            j5 = jUptimeMillis2;
                            i2 = i4;
                        } else if (l.longValue() < jUptimeMillis2) {
                            obwVar.remove(nzwVar2);
                            j2 = nzwVar2.h;
                            if (j2 == 0) {
                                nzwVar2.h = jUptimeMillis;
                                nzwVar2.b(nzwVar2.b);
                            } else {
                                j3 = jUptimeMillis - j2;
                                nzwVar2.h = jUptimeMillis;
                                f = nzwVar2.m;
                                ozwVar = nzwVar2.l;
                                if (f != Float.MAX_VALUE) {
                                    double d2 = ozwVar.i;
                                    long j10 = j3 / 2;
                                    i62 i62VarA4 = ozwVar.a(j10, nzwVar2.b, nzwVar2.a);
                                    ozw ozwVar4 = nzwVar2.l;
                                    ozwVar4.i = nzwVar2.m;
                                    nzwVar2.m = Float.MAX_VALUE;
                                    i62 i62VarA5 = ozwVar4.a(j10, i62VarA4.b, i62VarA4.c);
                                    f2 = i62VarA5.b;
                                    nzwVar2.b = f2;
                                    nzwVar2.a = i62VarA5.c;
                                } else {
                                    i62 i62VarA6 = ozwVar.a(j3, nzwVar2.b, nzwVar2.a);
                                    f2 = i62VarA6.b;
                                    nzwVar2.b = f2;
                                    nzwVar2.a = i62VarA6.c;
                                }
                                float fMax3 = Math.max(f2, nzwVar2.g);
                                nzwVar2.b = fMax3;
                                float fMin3 = Math.min(fMax3, nzwVar2.f);
                                nzwVar2.b = fMin3;
                                f3 = nzwVar2.a;
                                ozwVar2 = nzwVar2.l;
                                ozwVar2.getClass();
                                if (Math.abs(f3) < ozwVar2.e || Math.abs(fMin3 - ((float) ozwVar2.i)) >= ozwVar2.d) {
                                    z = z2 ? 1 : 0;
                                } else {
                                    nzwVar2.b = (float) nzwVar2.l.i;
                                    nzwVar2.a = 0.0f;
                                    z = true;
                                }
                                float fMin4 = Math.min(nzwVar2.b, nzwVar2.f);
                                nzwVar2.b = fMin4;
                                float fMax4 = Math.max(fMin4, nzwVar2.g);
                                nzwVar2.b = fMax4;
                                nzwVar2.b(fMax4);
                                if (z) {
                                    arrayList = nzwVar2.j;
                                    nzwVar2.e = z2;
                                    threadLocal = le1.f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new le1());
                                    }
                                    le1Var = (le1) threadLocal.get();
                                    le1Var.a.remove(nzwVar2);
                                    arrayList2 = le1Var.b;
                                    iIndexOf = arrayList2.indexOf(nzwVar2);
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        le1Var.e = true;
                                    }
                                    nzwVar2.h = 0L;
                                    nzwVar2.c = z2;
                                    i = z2 ? 1 : 0;
                                    r6 = z2;
                                    while (i < arrayList.size()) {
                                        if (arrayList.get(i) != null) {
                                            ep00 ep00Var2 = (ep00) arrayList.get(i);
                                            f4 = nzwVar2.b;
                                            fp00Var = ep00Var2.a;
                                            r14 = fp00Var.h;
                                            vazVar = vaz.d;
                                            if (f4 < 1.0f) {
                                                j6 = jUptimeMillis;
                                                long j11 = r14.z;
                                                lp00 lp00VarQ2 = r14.Q(r6);
                                                lp00Var = lp00VarQ2.t;
                                                lp00VarQ2.t = null;
                                                j7 = jUptimeMillis2;
                                                i3 = i4;
                                                nzwVar = nzwVar2;
                                                r14.G(-1L, fp00Var.a);
                                                r14.G(j11, -1L);
                                                fp00Var.a = j11;
                                                runnable = fp00Var.g;
                                                if (runnable != null) {
                                                    runnable.run();
                                                }
                                                r14.v.clear();
                                                if (lp00Var != null) {
                                                    lp00Var.z(lp00Var, vazVar, true);
                                                }
                                            } else {
                                                j6 = jUptimeMillis;
                                                j7 = jUptimeMillis2;
                                                i3 = i4;
                                                nzwVar = nzwVar2;
                                                r14.z(r14, vazVar, r6);
                                            }
                                            i++;
                                            jUptimeMillis = j6;
                                            i4 = i3;
                                            jUptimeMillis2 = j7;
                                            nzwVar2 = nzwVar;
                                            r6 = 0;
                                        } else {
                                            j6 = jUptimeMillis;
                                            j7 = jUptimeMillis2;
                                            i3 = i4;
                                            nzwVar = nzwVar2;
                                        }
                                        i++;
                                        jUptimeMillis = j6;
                                        i4 = i3;
                                        jUptimeMillis2 = j7;
                                        nzwVar2 = nzwVar;
                                        r6 = 0;
                                    }
                                    j4 = jUptimeMillis;
                                    j5 = jUptimeMillis2;
                                    i2 = i4;
                                    while (size >= 0) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                }
                            }
                            j4 = jUptimeMillis;
                            j5 = jUptimeMillis2;
                            i2 = i4;
                        } else {
                            j4 = jUptimeMillis;
                            j5 = jUptimeMillis2;
                            i2 = i4;
                        }
                    }
                    i4 = i2 + 1;
                    jUptimeMillis = j4;
                    jUptimeMillis2 = j5;
                    z2 = false;
                }
                if (le1Var2.e) {
                    for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        if (arrayList3.get(size2) == null) {
                            arrayList3.remove(size2);
                        }
                    }
                    le1Var2.e = false;
                }
                if (arrayList3.size() > 0) {
                    pl40 pl40Var = le1Var2.d;
                    if (pl40Var == null) {
                        pl40Var = new pl40(le1Var2.c);
                        le1Var2.d = pl40Var;
                    }
                    ((Choreographer) pl40Var.d).postFrameCallback((ke1) pl40Var.e);
                }
                break;
            default:
                Choreographer.getInstance().postFrameCallback(this);
                ivu ivuVar = (ivu) obj;
                Renderer renderer = ivuVar.i;
                ivuVar.d.getClass();
                Iterator it = ivuVar.m.iterator();
                while (it.hasNext()) {
                    ((l4n) it.next()).l(j);
                }
                if (ivuVar.j.isReadyToRender()) {
                    ivuVar.getCameraManipulator();
                    Function1 function1 = ivuVar.o;
                    if (function1 != null) {
                        function1.invoke(Long.valueOf(j));
                    }
                    SwapChain swapChain = ivuVar.v;
                    swapChain.getClass();
                    if (renderer.beginFrame(swapChain, j)) {
                        renderer.render(ivuVar.h);
                        renderer.endFrame();
                    }
                }
                ivuVar.z = Long.valueOf(j);
                break;
        }
    }
}
