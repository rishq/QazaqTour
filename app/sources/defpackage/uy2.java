package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.preference.PreferenceManager;
import android.widget.TextView;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uy2 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public uy2(byte b) {
        switch (b) {
            case 5:
                this.b = new s0g[32];
                this.c = new float[32];
                this.d = new byte[32];
                ohl ohlVar = kuu.a;
                this.e = new ohl();
                this.f = new ohl();
                break;
            default:
                this.b = al6.O(y9a.b);
                this.c = al6.O(Boolean.FALSE);
                e6x e6xVarO = al6.O(null);
                this.d = e6xVarO;
                this.e = oo3.s(e6xVarO);
                break;
        }
    }

    public static uy2 c(int i, Context context) {
        oo3.w("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, uvr.v);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListA = j740.A(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListA2 = j740.A(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListA3 = j740.A(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        swv swvVarA = swv.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0)).a();
        typedArrayObtainStyledAttributes.recycle();
        uy2 uy2Var = new uy2();
        oo3.A(rect.left);
        oo3.A(rect.top);
        oo3.A(rect.right);
        oo3.A(rect.bottom);
        uy2Var.b = rect;
        uy2Var.c = colorStateListA2;
        uy2Var.d = colorStateListA;
        uy2Var.e = colorStateListA3;
        uy2Var.a = dimensionPixelSize;
        uy2Var.f = swvVarA;
        return uy2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r10 < r3.c) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(long r10, defpackage.lop r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.d
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r1 = r9.e
            java.util.PriorityQueue r1 = (java.util.PriorityQueue) r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r2 == 0) goto L9f
            int r3 = r9.a
            if (r3 == 0) goto L9f
            r4 = -1
            if (r3 == r4) goto L2f
            int r3 = r1.size()
            int r5 = r9.a
            if (r3 < r5) goto L2f
            java.lang.Object r3 = r1.peek()
            v2t r3 = (defpackage.v2t) r3
            java.lang.String r5 = defpackage.va20.a
            long r5 = r3.c
            int r3 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r3 >= 0) goto L2f
            goto L9f
        L2f:
            java.lang.Object r3 = r9.c
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L3f
            lop r3 = new lop
            r3.<init>()
            goto L45
        L3f:
            java.lang.Object r3 = r3.pop()
            lop r3 = (defpackage.lop) r3
        L45:
            int r5 = r12.a()
            r3.J(r5)
            byte[] r5 = r12.a
            int r12 = r12.b
            byte[] r6 = r3.a
            int r7 = r3.a()
            r8 = 0
            java.lang.System.arraycopy(r5, r12, r6, r8, r7)
            java.lang.Object r12 = r9.f
            v2t r12 = (defpackage.v2t) r12
            if (r12 == 0) goto L6c
            long r5 = r12.c
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 != 0) goto L6c
            java.util.ArrayList r9 = r12.b
            r9.add(r3)
            return
        L6c:
            boolean r12 = r0.isEmpty()
            if (r12 == 0) goto L78
            v2t r12 = new v2t
            r12.<init>()
            goto L7e
        L78:
            java.lang.Object r12 = r0.pop()
            v2t r12 = (defpackage.v2t) r12
        L7e:
            java.util.ArrayList r0 = r12.b
            if (r2 == 0) goto L83
            r8 = 1
        L83:
            defpackage.ln1.w(r8)
            boolean r2 = r0.isEmpty()
            defpackage.ln1.F(r2)
            r12.c = r10
            r0.add(r3)
            r1.add(r12)
            r9.f = r12
            int r10 = r9.a
            if (r10 == r4) goto L9e
            r9.e(r10)
        L9e:
            return
        L9f:
            java.lang.Object r9 = r9.b
            w2t r9 = (defpackage.w2t) r9
            r9.c(r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy2.a(long, lop):void");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(yk6 yk6Var) {
        vxt vxtVar;
        if (yk6Var instanceof vxt) {
            vxtVar = (vxt) yk6Var;
            int i = vxtVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vxtVar.j = i - Level.ALL_INT;
            } else {
                vxtVar = new vxt(this, yk6Var);
            }
        } else {
            vxtVar = new vxt(this, yk6Var);
        }
        Object obj = vxtVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vxtVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            byte b = 3;
            nfd nfdVar = new nfd((e6x) this.b, (e6x) this.c, new mm(b, continuation, b));
            gs gsVar = new gs(2, continuation, (byte) 8);
            vxtVar.j = 1;
            if (cn3.N(nfdVar, gsVar, vxtVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    public void d(ebx ebxVar, Function0 function0) {
        ebxVar.getClass();
        ga gaVar = new ga(this, ebxVar, function0, (byte) 28);
        try {
            ((w5r) this.b).a.submit(new s5r(ebxVar, new ig5((Object) gaVar, (byte) 27))).getClass();
        } catch (RejectedExecutionException unused) {
            gaVar.invoke();
        }
    }

    public void e(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            v2t v2tVar = (v2t) priorityQueue.poll();
            String str = va20.a;
            int i2 = 0;
            while (true) {
                arrayList = v2tVar.b;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((w2t) this.b).c(v2tVar.c, (lop) arrayList.get(i2));
                ((ArrayDeque) this.c).push((lop) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            v2t v2tVar2 = (v2t) this.f;
            if (v2tVar2 != null && v2tVar2.c == v2tVar.c) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(v2tVar);
        }
    }

    public float f(s0g s0gVar) {
        int iD = w52.D((s0g[]) this.b, s0gVar);
        if (iD < 0) {
            return Float.NaN;
        }
        return ((float[]) this.c)[iD];
    }

    public CopyOnWriteArraySet g() {
        return (CopyOnWriteArraySet) ((v2y) this.f).getValue();
    }

    public BufferedInputStream h(ebx ebxVar) {
        ebxVar.getClass();
        try {
            return new BufferedInputStream(new FileInputStream(new File((File) ((v2y) this.e).getValue(), ebxVar.j)), 8192);
        } catch (FileNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            ((zxg) ((xxg) this.c)).c(gxg.d, th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i(boolean z, ckj ckjVar, nhl nhlVar) {
        char c;
        long j;
        long j2;
        long j3;
        bvh bvhVar;
        int i;
        char c2;
        long j4;
        ohl ohlVar = (ohl) this.e;
        ohl ohlVar2 = (ohl) this.f;
        int i2 = this.a;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) this.d)[i3];
            if (b == 3) {
                s0g s0gVar = ((s0g[]) this.b)[i3];
                s0gVar.getClass();
                ohlVar2.k(s0gVar);
            } else if (b != 0 && nhlVar != null) {
                s0g s0gVar2 = ((s0g[]) this.b)[i3];
                s0gVar2.getClass();
                ohl ohlVar3 = (ohl) nhlVar.j(s0gVar2);
                if (ohlVar3 != null) {
                    ohlVar.j(ohlVar3);
                }
            }
        }
        int i4 = this.a;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) this.d;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                s0g[] s0gVarArr = (s0g[]) this.b;
                s0gVarArr[i6 - i5] = s0gVarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = this.a;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((s0g[]) this.b)[i8] = null;
        }
        this.a -= i5;
        ckj ckjVarR0 = ckjVar.R0();
        Object[] objArr = ohlVar2.b;
        long[] jArr = ohlVar2.a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j5 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            int i10 = 0;
            j2 = 128;
            while (true) {
                long j6 = jArr[i10];
                j3 = 255;
                if ((((~j6) << c3) & j6 & j5) != j5) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j6 & 255) < 128) {
                            c2 = c3;
                            s0g s0gVar3 = (s0g) objArr[(i10 << 3) + i12];
                            j4 = j5;
                            ckj ckjVar2 = ckjVarR0 == null ? ckjVar : ckjVarR0;
                            ckj ckjVar3 = ckjVar2;
                            while (true) {
                                uy2 uy2Var = ckjVar3.n;
                                if (uy2Var != null) {
                                    i = i9;
                                    if (w52.t(s0gVar3, (s0g[]) uy2Var.b)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                i = i9;
                                ckj ckjVarR1 = ckjVar3.R0();
                                if (ckjVarR1 == null) {
                                    break;
                                }
                                ckjVar3 = ckjVarR1;
                                i9 = i;
                            }
                            nhl nhlVar2 = ckjVar3.o;
                            ohl ohlVar4 = nhlVar2 != null ? (ohl) nhlVar2.j(s0gVar3) : null;
                            if (ohlVar4 != null) {
                                ckjVar2.V0(ohlVar4);
                            }
                        } else {
                            i = i9;
                            c2 = c3;
                            j4 = j5;
                        }
                        j6 >>= i;
                        i12++;
                        c3 = c2;
                        j5 = j4;
                        i9 = i;
                    }
                    c = c3;
                    j = j5;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    c = c3;
                    j = j5;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j5 = j;
                i9 = 8;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        ohlVar2.b();
        Object[] objArr2 = ohlVar.b;
        long[] jArr2 = ohlVar.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j7 = jArr2[i13];
                if ((((~j7) << c) & j7 & j) != j) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j7 & j3) < j2 && (bvhVar = (bvh) ((wv20) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                bvhVar.U(false);
                            } else {
                                bvhVar.W(false);
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        ohlVar.b();
    }

    public void j(ebx ebxVar) {
        try {
            new File((File) ((v2y) this.e).getValue(), ebxVar.j).delete();
        } catch (Throwable th) {
            try {
                if (!(th instanceof FileNotFoundException)) {
                    ((zxg) ((xxg) this.c)).c(gxg.d, th);
                }
            } finally {
                g().remove(ebxVar);
            }
        }
    }

    public void k() {
        ((e6x) this.b).l(y9a.b);
        ((e6x) this.c).m(null, Boolean.FALSE);
        ((e6x) this.d).l(null);
        this.f = null;
        this.a = 0;
    }

    public void l(Runnable runnable) {
        n3y n3yVar = (n3y) this.b;
        if (n3yVar.a.getLooper().getThread().isAlive()) {
            n3yVar.e(runnable);
        }
    }

    public void m(int i) {
        ln1.F(i >= 0);
        this.a = i;
        e(i);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[PHI: r11
  0x0050: PHI (r11v2 java.lang.Object) = (r11v9 java.lang.Object), (r11v1 java.lang.Object) binds: [B:18:0x004d, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        if (defpackage.cn1.I(r8, r2) == r3) goto L29;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0086 -> B:30:0x0089). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.vo6 n(defpackage.yk6 r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.c
            e6x r0 = (defpackage.e6x) r0
            java.lang.Object r1 = r10.b
            e6x r1 = (defpackage.e6x) r1
            boolean r2 = r11 instanceof defpackage.wxt
            if (r2 == 0) goto L1b
            r2 = r11
            wxt r2 = (defpackage.wxt) r2
            int r3 = r2.j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.j = r3
            goto L20
        L1b:
            wxt r2 = new wxt
            r2.<init>(r10, r11)
        L20:
            java.lang.Object r11 = r2.h
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r2.j
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L3d
            if (r4 == r6) goto L39
            if (r4 != r5) goto L33
            defpackage.hzg.W(r11)
            goto L89
        L33:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r7
        L39:
            defpackage.hzg.W(r11)
            goto L50
        L3d:
            defpackage.hzg.W(r11)
        L40:
            lpn r11 = new lpn
            r4 = 10
            r11.<init>(r5, r7, r4)
            r2.j = r6
            java.lang.Object r11 = defpackage.cn3.N(r1, r11, r2)
            if (r11 != r3) goto L50
            goto L88
        L50:
            java.util.List r11 = (java.util.List) r11
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r0.m(r7, r4)
            int r4 = r11.size()
            if (r4 <= r6) goto L60
            r8 = 800(0x320, double:3.953E-321)
            goto L62
        L60:
            r8 = 1400(0x578, double:6.917E-321)
        L62:
            java.lang.Object r4 = r10.d
            e6x r4 = (defpackage.e6x) r4
            java.lang.Object r11 = kotlin.collections.CollectionsKt.U(r11)
            r4.l(r11)
        L6d:
            java.lang.Object r11 = r1.getValue()
            r4 = r11
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.Q(r6, r4)
            boolean r11 = r1.k(r11, r4)
            if (r11 == 0) goto L6d
            r2.j = r5
            java.lang.Object r11 = defpackage.cn1.I(r8, r2)
            if (r11 != r3) goto L89
        L88:
            return r3
        L89:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r0.m(r7, r11)
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy2.n(yk6):vo6");
    }

    public void o(ebx ebxVar, Function1 function1) throws IOException {
        v2y v2yVar = (v2y) this.e;
        String str = ebxVar.j;
        long jD = ((cr4) this.d).d() - CoreConstants.MILLIS_IN_ONE_WEEK;
        int i = this.a;
        if (jD > 0) {
            CopyOnWriteArraySet copyOnWriteArraySetG = g();
            ArrayList arrayList = new ArrayList();
            for (Object obj : copyOnWriteArraySetG) {
                if (((ebx) obj).a < jD) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j((ebx) it.next());
            }
        }
        boolean zContains = false;
        if (g().size() >= i) {
            LinkedHashSet linkedHashSetG = nuv.g(ebxVar, g());
            int size = linkedHashSetG.size() - i;
            if (size >= 0) {
                List listF0 = CollectionsKt.F0(size, CollectionsKt.B0(linkedHashSetG, new ne6((Object) new ms7(HttpConstants.CR), (byte) 4)));
                Iterator it2 = listF0.iterator();
                while (it2.hasNext()) {
                    j((ebx) it2.next());
                }
                zContains = listF0.contains(ebxVar);
            }
        }
        if (zContains) {
            return;
        }
        File fileCreateTempFile = File.createTempFile(str, DiskFileUpload.postfix, (File) v2yVar.getValue());
        try {
            fileCreateTempFile.getClass();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileCreateTempFile), 8192);
            try {
                function1.invoke(bufferedOutputStream);
                Unit unit = Unit.a;
                bufferedOutputStream.close();
                File file = new File((File) v2yVar.getValue(), str);
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                if (fileCreateTempFile.renameTo(file)) {
                    g().add(ebxVar);
                }
                fileCreateTempFile.delete();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(bufferedOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            fileCreateTempFile.delete();
            throw th3;
        }
    }

    public void p(TextView textView) {
        bmk bmkVar = new bmk();
        bmk bmkVar2 = new bmk();
        swv swvVar = (swv) this.f;
        bmkVar.setShapeAppearanceModel(swvVar);
        bmkVar2.setShapeAppearanceModel(swvVar);
        bmkVar.m((ColorStateList) this.d);
        float f = this.a;
        ColorStateList colorStateList = (ColorStateList) this.e;
        bmkVar.b.j = f;
        bmkVar.invalidateSelf();
        amk amkVar = bmkVar.b;
        if (amkVar.d != colorStateList) {
            amkVar.d = colorStateList;
            bmkVar.onStateChange(bmkVar.getState());
        }
        ColorStateList colorStateList2 = (ColorStateList) this.c;
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList2.withAlpha(30), bmkVar, bmkVar2);
        Rect rect = (Rect) this.b;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap weakHashMap = tj20.a;
        textView.setBackground(insetDrawable);
    }

    public void q(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        m2b m2bVar = ((d2b) this.d).b;
        ((Integer) obj2).getClass();
        int iIntValue = ((Integer) obj).intValue();
        m2bVar.X();
        m2bVar.l.h.b(40, iIntValue, 0).b();
        m2bVar.m.f(21, new c2b(iIntValue, (byte) 1));
    }

    public void r() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(y8c.a()).edit();
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", ((Long) this.b).longValue());
        Long l = (Long) this.c;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l == null ? 0L : l.longValue());
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.a);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", ((UUID) this.d).toString());
        editorEdit.apply();
        evt evtVar = (evt) this.f;
        if (evtVar != null) {
            SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(y8c.a()).edit();
            editorEdit2.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", evtVar.c);
            editorEdit2.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", evtVar.b);
            editorEdit2.apply();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r9 < r3.c) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s(long r9, defpackage.rd50 r11) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.d
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r1 = r8.c
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1
            java.lang.Object r2 = r8.e
            java.util.PriorityQueue r2 = (java.util.PriorityQueue) r2
            int r3 = r8.a
            if (r3 == 0) goto La1
            r4 = -1
            if (r3 == r4) goto L2b
            int r3 = r2.size()
            int r5 = r8.a
            if (r3 < r5) goto L2b
            java.lang.Object r3 = r2.peek()
            zr50 r3 = (defpackage.zr50) r3
            int r5 = defpackage.vi50.a
            long r5 = r3.c
            int r3 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r3 >= 0) goto L2b
            goto La1
        L2b:
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L37
            rd50 r1 = new rd50
            r1.<init>()
            goto L3d
        L37:
            java.lang.Object r1 = r1.pop()
            rd50 r1 = (defpackage.rd50) r1
        L3d:
            int r3 = r11.n()
            r1.g(r3)
            byte[] r3 = r11.a
            int r11 = r11.b
            byte[] r5 = r1.a
            int r6 = r1.n()
            r7 = 0
            java.lang.System.arraycopy(r3, r11, r5, r7, r6)
            java.lang.Object r11 = r8.f
            zr50 r11 = (defpackage.zr50) r11
            if (r11 == 0) goto L65
            long r5 = r11.c
            int r3 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r3 == 0) goto L5f
            goto L65
        L5f:
            java.util.ArrayList r8 = r11.b
            r8.add(r1)
            return
        L65:
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L71
            zr50 r11 = new zr50
            r11.<init>()
            goto L77
        L71:
            java.lang.Object r11 = r0.pop()
            zr50 r11 = (defpackage.zr50) r11
        L77:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 == 0) goto L81
            r7 = 1
        L81:
            defpackage.i150.d(r7)
            java.util.ArrayList r0 = r11.b
            boolean r0 = r0.isEmpty()
            defpackage.i150.f(r0)
            r11.c = r9
            java.util.ArrayList r9 = r11.b
            r9.add(r1)
            r2.add(r11)
            r8.f = r11
            int r9 = r8.a
            if (r9 == r4) goto La0
            r8.t(r9)
        La0:
            return
        La1:
            java.lang.Object r8 = r8.b
            qs50 r8 = (defpackage.qs50) r8
            r8.h(r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy2.s(long, rd50):void");
    }

    public void t(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            zr50 zr50Var = (zr50) priorityQueue.poll();
            int i2 = vi50.a;
            int i3 = 0;
            while (true) {
                arrayList = zr50Var.b;
                if (i3 >= arrayList.size()) {
                    break;
                }
                ((qs50) this.b).h(zr50Var.c, (rd50) arrayList.get(i3));
                ((ArrayDeque) this.c).push((rd50) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            zr50 zr50Var2 = (zr50) this.f;
            if (zr50Var2 != null && zr50Var2.c == zr50Var.c) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(zr50Var);
        }
    }

    public uy2(v2y v2yVar, w5r w5rVar, xxg xxgVar, cr4 cr4Var, int i, int i2) {
        i = (i2 & 16) != 0 ? 500 : i;
        this.b = w5rVar;
        this.c = xxgVar;
        this.d = cr4Var;
        this.a = i;
        this.e = myh.b(new zvc(v2yVar, (byte) 1));
        this.f = myh.b(new s7c(this, (byte) 3));
    }

    public uy2(Long l, Long l2) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = l;
        this.c = l2;
        this.d = uuidRandomUUID;
    }

    public uy2(qs50 qs50Var) {
        this.b = qs50Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public uy2(w2t w2tVar) {
        this.b = w2tVar;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }
}
