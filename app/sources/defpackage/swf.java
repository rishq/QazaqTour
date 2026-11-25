package defpackage;

import android.os.Bundle;
import android.view.View;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.util.LocationPromptFragment;
import com.mapbox.common.logger.LogPriority;
import com.typesafe.config.a;
import java.io.File;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class swf implements cm9, ex7, a7v, nbd, kox, zap, b5o, oe5, wij, y1e, oi6, zzw, nsx {
    public final /* synthetic */ byte b;
    public Object c;

    public swf(byte b) {
        this.b = b;
        switch (b) {
            case 8:
                this.c = new lop();
                break;
            case 14:
                break;
            case 23:
                this.c = new ypu((byte) 2);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                bxr bxrVar = cxr.b;
                bxrVar.getClass();
                this.c = bxrVar;
                break;
            default:
                this.c = new LinkedHashMap();
                break;
        }
    }

    public String A() {
        cxr cxrVar = (cxr) this.c;
        String string = new UUID(cxrVar.g(), cxrVar.g()).toString();
        string.getClass();
        char[] charArray = string.toCharArray();
        charArray.getClass();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            if (c != '-') {
                if (c != ' ') {
                    switch (c) {
                        case 'a':
                            sb.append('A');
                            break;
                        case 'b':
                            sb.append('B');
                            break;
                        case LogPriority.NONE /* 99 */:
                            sb.append('C');
                            break;
                        case 'd':
                            sb.append('D');
                            break;
                        case 'e':
                            sb.append('E');
                            break;
                        case 'f':
                            sb.append('F');
                            break;
                        default:
                            sb.append(c);
                            break;
                    }
                } else {
                    sb.append('0');
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public Object B(long j, thj thjVar, yk6 yk6Var) {
        o1h o1hVar;
        a80 a80VarG;
        List list;
        if (yk6Var instanceof o1h) {
            o1hVar = (o1h) yk6Var;
            int i = o1hVar.j;
            if ((i & Level.ALL_INT) != 0) {
                o1hVar.j = i - Level.ALL_INT;
            } else {
                o1hVar = new o1h(this, yk6Var);
            }
        } else {
            o1hVar = new o1h(this, yk6Var);
        }
        Object objB = o1hVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o1hVar.j;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objB);
            ti00 ti00Var = (ti00) this.c;
            yh00 yh00Var = new yh00(j, oxe.IsBackpackingTrailUseCase, null, thjVar, 12);
            o1hVar.j = 1;
            objB = ti00Var.b(yh00Var, o1hVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        t60 t60VarO = aij.O((xkz) objB);
        if (t60VarO != null && (a80VarG = t60VarO.g()) != null && (list = a80VarG.a) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.f(((z60) it.next()).b(), "backpacking")) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Enum C(yk6 yk6Var) {
        frn frnVar;
        if (yk6Var instanceof frn) {
            frnVar = (frn) yk6Var;
            int i = frnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                frnVar.j = i - Level.ALL_INT;
            } else {
                frnVar = new frn(this, yk6Var);
            }
        } else {
            frnVar = new frn(this, yk6Var);
        }
        Object objN = frnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = frnVar.j;
        if (i2 == 0) {
            hzg.W(objN);
            dsn dsnVar = (dsn) this.c;
            frnVar.j = 1;
            objN = ((jnn) dsnVar).n(frnVar);
            if (objN == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objN);
        }
        lzs lzsVar = (lzs) objN;
        if (lzsVar == null) {
            return mzs.LAUNCH_INITIAL_REFRESH;
        }
        return System.currentTimeMillis() - lzsVar.c >= 0 ? mzs.SKIP_INITIAL_REFRESH : mzs.LAUNCH_INITIAL_REFRESH;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b A[PHI: r8
  0x004b: PHI (r8v8 java.lang.Boolean) = (r8v5 java.lang.Boolean), (r8v10 java.lang.Boolean) binds: [B:20:0x0049, B:26:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if (r8 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object D(long r6, defpackage.yk6 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.p1h
            if (r0 == 0) goto L13
            r0 = r8
            p1h r0 = (defpackage.p1h) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            p1h r0 = new p1h
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r8)
            goto L5d
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            long r6 = r0.h
            defpackage.hzg.W(r8)
            goto L47
        L37:
            defpackage.hzg.W(r8)
            r0.h = r6
            r0.k = r4
            di00 r8 = defpackage.di00.c
            java.lang.Object r8 = r5.B(r6, r8, r0)
            if (r8 != r1) goto L47
            goto L5c
        L47:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 == 0) goto L50
        L4b:
            boolean r5 = r8.booleanValue()
            goto L63
        L50:
            r0.h = r6
            r0.k = r3
            ci00 r8 = defpackage.ci00.c
            java.lang.Object r8 = r5.B(r6, r8, r0)
            if (r8 != r1) goto L5d
        L5c:
            return r1
        L5d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 == 0) goto L62
            goto L4b
        L62:
            r5 = 0
        L63:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swf.D(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[PHI: r10 r11
  0x00b3: PHI (r10v15 java.lang.Object) = (r10v10 java.lang.Object), (r10v1 java.lang.Object) binds: [B:41:0x00b0, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r11v3 h1j) = (r11v1 h1j), (r11v16 h1j) binds: [B:41:0x00b0, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb A[PHI: r11
  0x00eb: PHI (r11v11 csn) = (r11v10 csn), (r11v10 csn), (r11v18 csn) binds: [B:54:0x00d7, B:56:0x00e8, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x010f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        if (r10 == r13) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ce, code lost:
    
        if (((defpackage.jnn) r0).e(r1) == r13) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fe, code lost:
    
        if (((defpackage.jnn) r0).q(r10, r1) == r13) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object E(defpackage.h1j r11, defpackage.x1p r12, defpackage.yk6 r13) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swf.E(h1j, x1p, yk6):java.lang.Object");
    }

    public void F(String str, long j, Throwable th, Map map) {
        map.getClass();
        Pair pair = new Pair(mcp.ParkIdAttributeKey, Long.valueOf(j));
        Pair pair2 = new Pair("error_name", th.getClass().getSimpleName());
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        ((ofy) this.c).a().m(qfj.ERROR, "park_download_error_".concat(str), "", th, sjk.h(sjk.e(pair, pair2, new Pair("error_message", message)), map), luv.b(pfj.a));
    }

    public void G() {
        l8a l8aVar = (l8a) ((h620) this.c).d.getValue();
        synchronized (l8aVar.e) {
            try {
                for (Map.Entry entry : l8aVar.a().entrySet()) {
                    String str = (String) entry.getKey();
                    k8a k8aVar = (k8a) entry.getValue();
                    if (k8aVar.b != pkr.USER_SESSION) {
                        l8aVar.b.a(baj.f0(str), k8aVar.a);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object H(fhm fhmVar, Continuation continuation) {
        Object objSend = ((sm3) this.c).send(fhmVar, continuation);
        return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        HomepageActivity homepageActivity = (HomepageActivity) this.c;
        int i = HomepageActivity.O1;
        q06.a((q06) homepageActivity.I1.getValue(), "HomepageActivity", str, str2);
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        d74 d74Var = (d74) this.c;
        ect ectVar = gct.c;
        d74Var.resumeWith(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nbd
    public Object b(xyu xyuVar, float f, Continuation continuation) {
        p2k p2kVar;
        if (continuation instanceof p2k) {
            p2kVar = (p2k) continuation;
            int i = p2kVar.j;
            if ((i & Level.ALL_INT) != 0) {
                p2kVar.j = i - Level.ALL_INT;
            } else {
                p2kVar = new p2k(this, (yk6) continuation);
            }
        } else {
            p2kVar = new p2k(this, (yk6) continuation);
        }
        Object objB = p2kVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = p2kVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            cn8 cn8Var = (cn8) this.c;
            p2kVar.j = 1;
            objB = cn8Var.b(xyuVar, f, p2kVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        ((Number) objB).floatValue();
        return new Float(0.0f);
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        ((d74) this.c).i(new vz(cj9Var, (byte) 25));
    }

    @Override // defpackage.a7v
    public void d(String str) {
        if (str == null) {
            return;
        }
        ((LocationPromptFragment) this.c).d0(str);
    }

    @Override // defpackage.y1e
    public ms5 e(unm unmVar, String str) {
        y1e y1eVar = (y1e) this.c;
        return y1eVar != null ? y1eVar.e(unmVar, str) : a.a(str, (lp3) unmVar.d).b;
    }

    @Override // defpackage.oi6
    public void f() {
        View view = (View) this.c;
        view.setAlpha(1.0f);
        view.animate().alpha(0.0f).setDuration(180L).setStartDelay(0L).start();
    }

    @Override // defpackage.a7v
    public boolean g(String str) {
        if (str == null) {
            return true;
        }
        ((LocationPromptFragment) this.c).d0(str);
        return true;
    }

    @Override // defpackage.wij
    public wij h(String str) {
        ((ftg) this.c).d = str;
        return this;
    }

    @Override // defpackage.cm9
    public void i(String str) {
        try {
            ErrorDialog errorDialog = new ErrorDialog();
            Bundle bundle = new Bundle();
            bundle.putString("ERROR_MESSAGE", str);
            errorDialog.setArguments(bundle);
            errorDialog.b0(((HomepageActivity) this.c).getSupportFragmentManager(), "ErrorDialog");
        } catch (IllegalStateException e) {
            y.i("MapLayerMenuSheetFragment", "Unable to display error: " + str, e);
        }
    }

    @Override // defpackage.y1e
    public ms5 j(unm unmVar, String str) {
        return ((y1e) this.c).j(unmVar, str);
    }

    @Override // defpackage.wij
    public wij k(String str) {
        ((ftg) this.c).e = str;
        return this;
    }

    @Override // defpackage.nsx
    public String m() {
        return ((rsx) this.c).c;
    }

    @Override // defpackage.y1e
    public ms5 n(unm unmVar, File file) {
        y1e y1eVar = (y1e) this.c;
        if (y1eVar != null) {
            return y1eVar.n(unmVar, file);
        }
        lp3 lp3Var = (lp3) unmVar.d;
        ecw ecwVar = qr5.a;
        return ((e2) jcw.a(new mr5(), file.getPath(), lp3Var)).c.b;
    }

    @Override // defpackage.kox
    public void o(byte[] bArr, int i, int i2, jox joxVar, q96 q96Var) {
        yz6 yz6VarA;
        lop lopVar = (lop) this.c;
        lopVar.K(i2 + i, bArr);
        lopVar.M(i);
        ArrayList arrayList = new ArrayList();
        while (lopVar.a() > 0) {
            ln1.v("Incomplete Mp4Webvtt Top Level box header found.", lopVar.a() >= 8);
            int iM = lopVar.m();
            if (lopVar.m() == 1987343459) {
                int i3 = iM - 8;
                CharSequence charSequenceF = null;
                wz6 wz6VarA = null;
                while (i3 > 0) {
                    ln1.v("Incomplete vtt cue box header found.", i3 >= 8);
                    int iM2 = lopVar.m();
                    int iM3 = lopVar.m();
                    int i4 = iM2 - 8;
                    byte[] bArr2 = lopVar.a;
                    int i5 = lopVar.b;
                    String str = va20.a;
                    String str2 = new String(bArr2, i5, i4, StandardCharsets.UTF_8);
                    lopVar.N(i4);
                    i3 = (i3 - 8) - i4;
                    if (iM3 == 1937011815) {
                        z130 z130Var = new z130();
                        a230.e(str2, z130Var);
                        wz6VarA = z130Var.a();
                    } else if (iM3 == 1885436268) {
                        charSequenceF = a230.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (wz6VarA != null) {
                    wz6VarA.a = charSequenceF;
                    wz6VarA.b = null;
                    yz6VarA = wz6VarA.a();
                } else {
                    Pattern pattern = a230.a;
                    z130 z130Var2 = new z130();
                    z130Var2.c = charSequenceF;
                    yz6VarA = z130Var2.a().a();
                }
                arrayList.add(yz6VarA);
            } else {
                lopVar.N(iM - 8);
            }
        }
        q96Var.accept(new u17(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        d74 d74Var = (d74) this.c;
        ect ectVar = gct.c;
        d74Var.resumeWith(hzg.p(th));
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        exc.getClass();
        ((tw3) ((dgn) this.c).d).b(exc);
    }

    @Override // defpackage.nsx
    public void q(msx msxVar) {
        rsx rsxVar = (rsx) this.c;
        int length = rsxVar.e.length;
        for (int i = 1; i < length; i++) {
            int i2 = rsxVar.e[i];
            if (i2 == 1) {
                msxVar.p(i, rsxVar.f[i]);
            } else if (i2 == 2) {
                msxVar.s(rsxVar.g[i], i);
            } else if (i2 == 3) {
                String str = rsxVar.h[i];
                str.getClass();
                msxVar.r0(i, str);
            } else if (i2 == 4) {
                byte[] bArr = rsxVar.i[i];
                bArr.getClass();
                msxVar.G0(i, bArr);
            } else if (i2 == 5) {
                msxVar.t(i);
            }
        }
    }

    @Override // defpackage.y1e
    public ms5 s(unm unmVar, URL url) {
        y1e y1eVar = (y1e) this.c;
        return y1eVar != null ? y1eVar.s(unmVar, url) : yop.f(url, (lp3) unmVar.d).g().c.b;
    }

    @Override // defpackage.oi6
    public void t() {
        View view = (View) this.c;
        view.setAlpha(0.0f);
        view.animate().alpha(1.0f).setDuration(180L).setStartDelay(70L).start();
    }

    public String toString() {
        switch (this.b) {
            case 17:
                return ((ftg) this.c).r(getClass().getSimpleName());
            default:
                return super.toString();
        }
    }

    @Override // defpackage.zzw
    public yzw u() {
        return (ypu) this.c;
    }

    @Override // defpackage.ex7
    public Iterable v(Object obj) {
        qbh qbhVar = (qbh) this.c;
        Collection collectionC = ((x9l) obj).f().c();
        collectionC.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            do4 do4VarC = ((vmh) it.next()).c0().C();
            x9l x9lVarA = null;
            do4 do4VarQ0 = do4VarC != null ? do4VarC.q0() : null;
            x9l x9lVar = do4VarQ0 instanceof x9l ? (x9l) do4VarQ0 : null;
            if (x9lVar != null && (x9lVarA = qbhVar.a(x9lVar)) == null) {
                x9lVarA = x9lVar;
            }
            if (x9lVarA != null) {
                arrayList.add(x9lVarA);
            }
        }
        return arrayList;
    }

    public void w(ceh cehVar, Function1 function1) {
        cehVar.getClass();
        function1.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        if (linkedHashMap.containsKey(cehVar)) {
            i1f.g(46, "A `initializer` with the same `clazz` has already been added: ", cehVar.t());
        } else {
            linkedHashMap.put(cehVar, new gl20(cehVar, function1));
        }
    }

    public kk x() {
        Collection collectionValues = ((LinkedHashMap) this.c).values();
        collectionValues.getClass();
        gl20[] gl20VarArr = (gl20[]) collectionValues.toArray(new gl20[0]);
        return new kk((gl20[]) Arrays.copyOf(gl20VarArr, gl20VarArr.length), (byte) 2);
    }

    @Override // defpackage.wij
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public e1v build() {
        return (e1v) ((ftg) this.c).f(new p7t((byte) 5));
    }

    public void z() {
        l8a l8aVar = (l8a) ((h620) this.c).d.getValue();
        synchronized (l8aVar.e) {
            try {
                Iterator it = l8aVar.a().entrySet().iterator();
                while (it.hasNext()) {
                    if (((k8a) ((Map.Entry) it.next()).getValue()).b == pkr.USER_SESSION) {
                        it.remove();
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.y1e
    public y1e l() {
        return this;
    }

    public swf(xiv xivVar) {
        this.b = (byte) 18;
        xivVar.getClass();
        this.c = xivVar;
    }

    public swf(ti00 ti00Var) {
        this.b = (byte) 2;
        ti00Var.getClass();
        this.c = ti00Var;
    }

    public swf(h620 h620Var) {
        this.b = (byte) 11;
        h620Var.getClass();
        this.c = h620Var;
    }

    public swf(s7s s7sVar) {
        this.b = (byte) 19;
        s7sVar.getClass();
        this.c = s7sVar;
    }

    public swf(id8 id8Var) {
        this.b = (byte) 5;
        id8Var.getClass();
        this.c = id8Var;
    }

    public /* synthetic */ swf(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public swf(dsn dsnVar) {
        this.b = (byte) 10;
        dsnVar.getClass();
        this.c = dsnVar;
    }

    public swf(ofy ofyVar, byte b) {
        this.b = b;
        ofyVar.getClass();
        switch (b) {
            case 13:
                this.c = ofyVar;
                break;
            default:
                this.c = ut3.I(64, null, new jhb(ofyVar, (byte) 2), 2);
                break;
        }
    }

    public swf(h1v h1vVar, String str) {
        this.b = (byte) 17;
        this.c = new ftg(str, ltg.COUNTER, mtg.LONG, h1vVar);
    }

    public swf(y5z y5zVar, y5z y5zVar2) {
        this.b = (byte) 25;
        this.c = y5zVar;
    }

    public swf(rk5 rk5Var) {
        this.b = (byte) 6;
        this.c = uhj.H(rk5Var);
    }
}
