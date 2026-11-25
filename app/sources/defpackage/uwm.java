package defpackage;

import android.content.ClipDescription;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.y;
import ch.qos.logback.classic.net.SyslogAppender;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uwm {
    public static volatile twm a;
    public static final gh5 b = new gh5(false, -1144807130, new if4(8));
    public static final gh5 c = new gh5(false, -818405763, new kh5(11));
    public static final gh5 d = new gh5(false, -1183050040, new rh5(28));
    public static final gh5 e = new gh5(false, 144056006, new yh5(29));
    public static final gh5 f = new gh5(false, -750448408, new gi5(27));
    public static final pv5 g = new pv5();
    public static final p h = new p((byte) 28);
    public static final ne6 i = new ne6((Object) new ne6((Object) new ne6((Object) new lsw(1), (byte) 25), (byte) 26), (byte) 27);
    public static final Object j = new Object();
    public static final /* synthetic */ int k = 0;

    public static final vdh A(nkh nkhVar) {
        nkhVar.getClass();
        gkh gkhVar = vdh.c;
        gkhVar.getClass();
        return (vdh) u8o.N(nkhVar.g, gkhVar);
    }

    public static y9a B() {
        return y9a.b;
    }

    public static final boolean C(tq4 tq4Var) {
        ClipDescription primaryClipDescription = ((h31) tq4Var).a.a().getPrimaryClipDescription();
        return primaryClipDescription != null && primaryClipDescription.hasMimeType("text/*");
    }

    public static GalleryPagerFragment D(String str) {
        str.getClass();
        GalleryPagerFragment galleryPagerFragment = new GalleryPagerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("GALLERY KEY", str);
        galleryPagerFragment.setArguments(bundle);
        return galleryPagerFragment;
    }

    public static ConfirmationDialogFragment E(int i2) {
        ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
        sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", i2, confirmationDialogFragment);
        return confirmationDialogFragment;
    }

    public static a20 F(String str, a20 a20Var) {
        o3h o3hVar;
        Object next;
        String str2;
        str.getClass();
        alk alkVarE = new Regex("^P([1-9]*)([DWMY])").e(str);
        a20 q10Var = null;
        List listB = alkVarE != null ? alkVarE.b() : null;
        Integer intOrNull = (listB == null || (str2 = (String) CollectionsKt.W(1, listB)) == null) ? null : StringsKt.toIntOrNull(str2);
        n3h n3hVar = o3h.Companion;
        String str3 = listB != null ? (String) CollectionsKt.W(2, listB) : null;
        n3hVar.getClass();
        if (str3 != null) {
            Iterator<E> it = o3h.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((o3h) next).getIndicator(), str3));
            o3hVar = (o3h) next;
        } else {
            o3hVar = null;
        }
        if (o3hVar != null && intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            int i2 = bb3.a[o3hVar.ordinal()];
            if (i2 == 1) {
                q10Var = new q10(iIntValue);
            } else if (i2 == 2) {
                q10Var = new w10(iIntValue);
            } else if (i2 == 3) {
                q10Var = new t10(iIntValue);
            } else {
                if (i2 != 4) {
                    k530.a();
                    return null;
                }
                q10Var = new z10(iIntValue);
            }
        }
        return q10Var == null ? a20Var : q10Var;
    }

    public static f2l G(d7c d7cVar, boolean z, boolean z2) {
        s4f s4fVar;
        if (z) {
            s4fVar = z2 ? q9g.e : null;
        } else {
            s4fVar = q9g.d;
        }
        f2l f2lVarP = new kx50((byte) 29).p(d7cVar, s4fVar, 0);
        if (f2lVarP == null || f2lVarP.a.length == 0) {
            return null;
        }
        return f2lVarP;
    }

    public static p9b H(lop lopVar) {
        lopVar.N(1);
        int iC = lopVar.C();
        long j2 = ((long) lopVar.b) + ((long) iC);
        int i2 = iC / 18;
        long[] jArrCopyOf = new long[i2];
        long[] jArrCopyOf2 = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            long jT = lopVar.t();
            if (jT == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                break;
            }
            jArrCopyOf[i3] = jT;
            jArrCopyOf2[i3] = lopVar.t();
            lopVar.N(2);
        }
        lopVar.N((int) (j2 - ((long) lopVar.b)));
        return new p9b(jArrCopyOf, jArrCopyOf2, (byte) 3);
    }

    public static ko40 I(int i2, f9c f9cVar) {
        return new ko40(new tvq(i2), f9cVar, g);
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public static final defpackage.sq4 J(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r21v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
    
        if (r4.equals("state") == false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d2, code lost:
    
        if (r4.equals("place") == false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012f, code lost:
    
        if (r4.equals("city") == false) goto L174;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.Set, pwb] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v31, types: [y9a] */
    /* JADX WARN: Type inference failed for: r9v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.pwb K(defpackage.myb r24, defpackage.tfj r25) {
        /*
            Method dump skipped, instruction units count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uwm.K(myb, tfj):pwb");
    }

    public static final npx L(mxb mxbVar) {
        if (mxbVar != null) {
            if (mxbVar instanceof fyb) {
                fyb fybVar = (fyb) mxbVar;
                String str = fybVar.a;
                Long l = fybVar.b;
                String str2 = fybVar.c;
                return new mpx(fybVar.h, l, str, str2 != null ? StringsKt.Y("partner-collections/", str2) : null, fybVar.d, fybVar.e, fybVar.f, fybVar.g);
            }
            if (mxbVar instanceof qxb) {
                qxb qxbVar = (qxb) mxbVar;
                return new lpx(qxbVar.h, qxbVar.b, qxbVar.a, qxbVar.c, qxbVar.d, qxbVar.e, qxbVar.f, qxbVar.g);
            }
            if (mxbVar instanceof nyb) {
                return null;
            }
        }
        k530.a();
        return null;
    }

    public static final fdi M(zep zepVar) {
        ddi ddiVar;
        zepVar.getClass();
        String str = zepVar.a;
        String str2 = zepVar.b;
        String str3 = zepVar.d;
        switch (rdi.a[zepVar.c.ordinal()]) {
            case 1:
                ddiVar = ddi.ContactPhone;
                break;
            case 2:
                ddiVar = ddi.External;
                break;
            case 3:
                ddiVar = ddi.ParkAccessibility;
                break;
            case 4:
                ddiVar = ddi.ParkAlerts;
                break;
            case 5:
                ddiVar = ddi.ParkHoursContact;
                break;
            case 6:
                ddiVar = ddi.ParkPassesFees;
                break;
            default:
                k530.a();
                return null;
        }
        return new fdi(str, str2, str3, ddiVar);
    }

    public static final ppx N(myb mybVar) {
        cke ckeVar;
        Long l = mybVar.c;
        String str = mybVar.g;
        Double d2 = mybVar.i;
        txb txbVar = mybVar.j;
        cke ckeVar2 = null;
        if (txbVar != null) {
            Double d3 = txbVar.a;
            double dDoubleValue = d3 != null ? d3.doubleValue() : 0.0d;
            Double d4 = txbVar.b;
            ckeVar = new cke(dDoubleValue, d4 != null ? d4.doubleValue() : 0.0d);
        } else {
            ckeVar = null;
        }
        txb txbVar2 = mybVar.k;
        if (txbVar2 != null) {
            Double d5 = txbVar2.a;
            double dDoubleValue2 = d5 != null ? d5.doubleValue() : 0.0d;
            Double d6 = txbVar2.b;
            ckeVar2 = new cke(dDoubleValue2, d6 != null ? d6.doubleValue() : 0.0d);
        }
        return new ppx(l, str, d2, ckeVar, ckeVar2, mybVar.J, mybVar.L, mybVar.N);
    }

    public static String O(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            synchronized (j) {
                Throwable cause = th;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th).trim().replace(SyslogAppender.DEFAULT_STACKTRACE_PATTERN, "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else {
            strReplace = null;
        }
        return !TextUtils.isEmpty(strReplace) ? u.j(str, "\n  ", strReplace.replace("\n", "\n  "), "\n") : str;
    }

    public static void P(String str, String str2) {
        synchronized (j) {
            Log.d(str, O(str2, null));
        }
    }

    public static void Q(String str, String str2) {
        synchronized (j) {
            Log.e(str, O(str2, null));
        }
    }

    public static void R(String str, String str2, Throwable th) {
        synchronized (j) {
            Log.e(str, O(str2, th));
        }
    }

    public static void S(String str, String str2) {
        synchronized (j) {
            Log.i(str, O(str2, null));
        }
    }

    public static void T(String str, String str2) {
        synchronized (j) {
            Log.w(str, O(str2, null));
        }
    }

    public static void U(String str, String str2, Throwable th) {
        synchronized (j) {
            Log.w(str, O(str2, th));
        }
    }

    public static final void a(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-58704742);
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = hz8.d.d(wceVar);
            float f2 = y29.l;
            bx9 bx9Var = lm5.h;
            float fX0 = ((j39) wceVar.n(bx9Var)).x0(f2);
            float fX1 = ((j39) wceVar.n(bx9Var)).x0(1.0f);
            o7l o7lVarN = yg8.n(hzg.i(o7lVar, pwt.b(f2)), ry8.d.d(wceVar), bb20.k);
            boolean zE = wceVar.e(fX1) | wceVar.e(fX0) | wceVar.g(jD);
            Object objO0 = wceVar.o0();
            if (zE || objO0 == qk5.a) {
                objO0 = new tt(fX1, fX0, jD);
                wceVar.R0(objO0);
            }
            o7l o7lVarH0 = ut3.H0(b.c(yg8.x(o7lVarN, (Function1) objO0), false, uq50.d0(wceVar, R.string.add_a_photo), null, function0, 13), 0.0f, y29.G, 1);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(gx8.l, null, null, m8g.Small, l29.d, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i2, b2);
        }
    }

    public static final void b(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        o7l o7lVar2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-541060422);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            fb20 fb20Var = fb20.d;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            o7lVar2 = o7lVar;
            function1 = function0;
            fb20Var.t(o7lVar2, function1, null, null, null, null, false, uq50.d0(wceVar, R.string.add_a_photo), wceVar, ((i3 << 6) & 7168) | 432 | ((i3 << 12) & 57344));
        } else {
            o7lVar2 = o7lVar;
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function1, o7lVar2, i2, b2);
        }
    }

    public static final void c(y3e y3eVar, o7l o7lVar, Function1 function1, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1985291610);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(y3eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            o7l o7lVar3 = i5 != 0 ? l7l.b : o7lVar;
            d(y3eVar, o7lVar3, null, null, function1, wceVar, (i4 & 14) | 384 | (i4 & SyslogConstants.LOG_ALERT) | ((i4 << 6) & 57344));
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 0, i2, i3, (Object) y3eVar, (Object) o7lVar2, (Object) function1);
        }
    }

    public static final void d(y3e y3eVar, o7l o7lVar, Function1 function1, Function1 function2, Function1 function3, rk5 rk5Var, int i2) {
        int i3;
        Function1 function4;
        Function1 function5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(509101952);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(y3eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.j(function3) ? 16384 : 8192;
        }
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new z9((byte) 27);
                wceVar.R0(objO0);
            }
            function4 = (Function1) objO0;
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            boolean zH = wceVar.h(view);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                try {
                    objO1 = y.D(view);
                } catch (IllegalStateException unused) {
                    objO1 = null;
                }
                wceVar.R0(objO1);
            }
            Fragment fragment = (Fragment) objO1;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zJ = ((i4 & 14) == 4) | wceVar.j(fragment);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                objO2 = new o1(fragment, y3eVar, (byte) 9);
                wceVar.R0(objO2);
            }
            Function1 function6 = (Function1) objO2;
            if (function1 == null) {
                wceVar.F0(1128074792);
                wceVar.w(false);
                function5 = null;
            } else {
                wceVar.F0(1128074793);
                boolean zH2 = wceVar.h(function1);
                Object objO3 = wceVar.o0();
                if (zH2 || objO3 == pk5Var) {
                    objO3 = new qq(function1, b2);
                    wceVar.R0(objO3);
                }
                function5 = (Function1) objO3;
                wceVar.w(false);
            }
            boolean zJ2 = ((i4 & 7168) == 2048) | wceVar.j(fragment) | wceVar.j(context);
            Object objO4 = wceVar.o0();
            if (zJ2 || objO4 == pk5Var) {
                objO4 = new lr((Object) function4, (Object) fragment, (Object) context, (byte) 3);
                wceVar.R0(objO4);
            }
            Function1 function7 = (Function1) objO4;
            boolean z = (57344 & i4) == 16384;
            Object objO5 = wceVar.o0();
            if (z || objO5 == pk5Var) {
                objO5 = new qq(function3, (byte) 5);
                wceVar.R0(objO5);
            }
            szr.d(function6, o7lVar, function5, function7, (Function1) objO5, wceVar, i4 & SyslogConstants.LOG_ALERT, 0);
        } else {
            wceVar.w0();
            function4 = function2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(y3eVar, o7lVar, function1, function4, function3, i2);
        }
    }

    public static final void e(iym iymVar, Function0 function0, o7l o7lVar, boolean z, rk5 rk5Var, int i2, int i3) {
        int i4;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1523237215);
        int i5 = i2 | (wceVar.h(iymVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
        } else {
            i4 = i5 | (wceVar.i(z) ? 2048 : 1024);
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z3 = i6 != 0 ? true : z;
            int i7 = i4;
            zvz.d(new bpy(iymVar.A()), function0, iymVar.H(), o7lVar, iymVar.v(), iymVar.w(), z3, false, null, wceVar, (i7 & SyslogConstants.LOG_ALERT) | ((i7 << 3) & 7168) | ((i7 << 9) & 3670016), 384);
            z2 = z3;
        } else {
            wceVar.w0();
            z2 = z;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yo5((byte) 1, i2, i3, o7lVar, iymVar, function0, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022f  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:62:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0115  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126  */
    /* JADX WARN: Code duplicated, block: B:70:0x0129  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0138  */
    /* JADX WARN: Code duplicated, block: B:77:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x0147  */
    /* JADX WARN: Code duplicated, block: B:83:0x0176  */
    /* JADX WARN: Code duplicated, block: B:86:0x018c  */
    /* JADX WARN: Code duplicated, block: B:87:0x018f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0197  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:99:0x0224  */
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
    public static final void f(final float f2, final float f3, Boolean bool, int i2, rk5 rk5Var, final int i3, final int i4) {
        Boolean bool2;
        int i5;
        int i6;
        int i7;
        boolean z;
        final Boolean bool3;
        final int i8;
        f6s f6sVarE;
        Continuation continuation;
        int i9;
        Context context;
        boolean zH;
        Object objO0;
        pk5 pk5Var;
        final l61 l61Var;
        boolean zH2;
        Object objO1;
        final l61 l61Var2;
        boolean zH3;
        Object objO2;
        final l61 l61Var3;
        boolean zH4;
        Object objO3;
        final l61 l61Var4;
        Object objO4;
        hb1 hb1Var;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objO5;
        hb1 hb1Var2;
        final float fFloatValue;
        Object objO6;
        boolean z5;
        boolean zE;
        Object objO7;
        int i10;
        float f4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1520323392);
        int i11 = (wceVar.e(f2) ? 32 : 16) | i3 | (wceVar.e(f3) ? 256 : 128);
        int i12 = i4 & 8;
        if (i12 == 0) {
            if ((i3 & 3072) == 0) {
                bool2 = bool;
                i11 |= wceVar.h(bool2) ? 2048 : 1024;
            }
            i5 = i4 & 16;
            if (i5 != 0) {
                if ((i3 & 24576) == 0) {
                    i6 = i2;
                    if (wceVar.f(i6)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i11 |= i7;
                }
                if ((i11 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i11 & 1, z)) {
                    continuation = null;
                    if (i12 != 0) {
                        bool2 = null;
                    }
                    if (i5 != 0) {
                        i9 = 450;
                    } else {
                        i9 = i6;
                    }
                    context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                    zH = wceVar.h(context);
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = q(R.drawable.scrim_top_left, context);
                        wceVar.R0(objO0);
                    }
                    l61Var = (l61) objO0;
                    zH2 = wceVar.h(context);
                    objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = q(R.drawable.scrim_top_right, context);
                        wceVar.R0(objO1);
                    }
                    l61Var2 = (l61) objO1;
                    zH3 = wceVar.h(context);
                    objO2 = wceVar.o0();
                    if (zH3 || objO2 == pk5Var) {
                        objO2 = q(R.drawable.scrim_bottom_right, context);
                        wceVar.R0(objO2);
                    }
                    l61Var3 = (l61) objO2;
                    zH4 = wceVar.h(context);
                    objO3 = wceVar.o0();
                    if (zH4 || objO3 == pk5Var) {
                        objO3 = q(R.drawable.scrim_bottom_left, context);
                        wceVar.R0(objO3);
                    }
                    l61Var4 = (l61) objO3;
                    Configuration configuration = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
                    bx9 bx9Var = lm5.h;
                    float fB = configuration.screenHeightDp * ((j39) wceVar.n(bx9Var)).b();
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        if (Intrinsics.f(bool2, Boolean.TRUE)) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        objO4 = cn3.a(f4);
                        wceVar.R0(objO4);
                    }
                    hb1Var = (hb1) objO4;
                    if ((i11 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zJ = z2 | wceVar.j(hb1Var);
                    if ((57344 & i11) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zJ | z3;
                    objO5 = wceVar.o0();
                    if (!z4 || objO5 == pk5Var) {
                        hb1Var2 = hb1Var;
                        Boolean bool4 = bool2;
                        objO5 = new x72((Object) bool4, (Object) hb1Var2, i9, continuation, (byte) 2);
                        bool3 = bool4;
                        wceVar.R0(objO5);
                    } else {
                        hb1Var2 = hb1Var;
                        bool3 = bool2;
                    }
                    isg.k(wceVar, bool3, (Function2) objO5);
                    fFloatValue = ((Number) hb1Var2.e()).floatValue();
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    objO6 = wceVar.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new gq3((byte) 16);
                        wceVar.R0(objO6);
                    }
                    o7l o7lVarZ = ln1.Z(o7lVarD, (Function1) objO6);
                    if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zE = z5 | ((i11 & 896) == 256) | wceVar.e(fFloatValue) | wceVar.j(l61Var) | wceVar.j(l61Var2) | wceVar.j(l61Var4) | wceVar.j(l61Var3);
                    objO7 = wceVar.o0();
                    if (!zE || objO7 == pk5Var) {
                        i10 = 0;
                        Function1 function1 = new Function1() { // from class: q44
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                jt3 jt3Var = (jt3) obj;
                                jt3Var.getClass();
                                final float fB2 = jt3Var.b() * 16.0f;
                                final float fB3 = jt3Var.b() * f2;
                                final float fB4 = jt3Var.b() * f3;
                                final float fB5 = jt3Var.b() * 30.0f;
                                final float f5 = fFloatValue;
                                final l61 l61Var5 = l61Var;
                                final l61 l61Var6 = l61Var2;
                                final l61 l61Var7 = l61Var4;
                                final l61 l61Var8 = l61Var3;
                                return jt3Var.c(new Function1() { // from class: s44
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        float f6;
                                        float f7;
                                        dvh dvhVar = (dvh) obj2;
                                        dvhVar.getClass();
                                        dvhVar.a();
                                        m74 m74Var = dvhVar.b;
                                        float f8 = f5;
                                        float f9 = fB2;
                                        float f10 = (1.0f - f8) * f9;
                                        float f11 = fB3;
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9 - f10)) << 32) | (((long) Float.floatToRawIntBits(f11 - f10)) & 4294967295L);
                                        float f12 = fB4;
                                        float f13 = (f10 * 2.0f) + f12;
                                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                                        float fV = p45.V(0.3f, 1.0f, f8);
                                        long j2 = vz4.e;
                                        float f14 = fB5;
                                        dvh dvhVar2 = dvhVar;
                                        yr9.t0(dvhVar2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), null, 0.0f, SyslogConstants.LOG_ALERT);
                                        l61 l61Var9 = l61Var5;
                                        if (l61Var9 != null) {
                                            f7 = fV;
                                            uwm.g(f8, dvhVar2, f7, l61Var9, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L));
                                            f6 = f8;
                                            dvhVar2 = dvhVar2;
                                        } else {
                                            f6 = f8;
                                            f7 = fV;
                                        }
                                        l61 l61Var10 = l61Var6;
                                        if (l61Var10 != null) {
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                            Bitmap bitmap = l61Var10.a;
                                            float f15 = f6;
                                            dvh dvhVar3 = dvhVar2;
                                            uwm.g(f15, dvhVar3, f7, l61Var10, (((long) Float.floatToRawIntBits((fIntBitsToFloat - bitmap.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap.getWidth()) << 32));
                                            f6 = f15;
                                            dvhVar2 = dvhVar3;
                                        }
                                        l61 l61Var11 = l61Var7;
                                        if (l61Var11 != null) {
                                            float f16 = f11 + f12;
                                            Bitmap bitmap2 = l61Var11.a;
                                            float height = f16 - bitmap2.getHeight();
                                            long jFloatToRawIntBits3 = Float.floatToRawIntBits(f9);
                                            float f17 = f6;
                                            dvh dvhVar4 = dvhVar2;
                                            uwm.g(f17, dvhVar4, f7, l61Var11, (((long) Float.floatToRawIntBits(height)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (((long) Float.floatToRawIntBits((f16 + f9) - bitmap2.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
                                            f6 = f17;
                                            dvhVar2 = dvhVar4;
                                        }
                                        l61 l61Var12 = l61Var8;
                                        if (l61Var12 != null) {
                                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                            Bitmap bitmap3 = l61Var12.a;
                                            float f18 = f11 + f12;
                                            float f19 = f6;
                                            uwm.g(f19, dvhVar2, f7, l61Var12, (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - bitmap3.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f18 - bitmap3.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap3.getWidth())) << 32) | (((long) Float.floatToRawIntBits((f18 + f9) - bitmap3.getHeight())) & 4294967295L));
                                        }
                                        return Unit.a;
                                    }
                                });
                            }
                        };
                        wceVar.R0(function1);
                        objO7 = function1;
                    } else {
                        i10 = 0;
                    }
                    o7l o7lVarY = yg8.y(o7lVarZ, (Function1) objO7);
                    mx8 mx8Var = zfx.a;
                    x19 x19Var = x19.d;
                    rj3.a(yg8.m(o7lVarY, ofj.M(iz4.j(new vz4(vz4.c(x19Var.d(wceVar), 0.3f)), new vz4(vz4.c(x19Var.d(wceVar), 0.9f))), fB - ((j39) wceVar.n(bx9Var)).x0(233.0f), 0.0f, 4), 0, 0.0f, 6), wceVar, i10);
                    i8 = i9;
                } else {
                    wceVar.w0();
                    bool3 = bool2;
                    i8 = i6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: r44
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            uwm.f(f2, f3, bool3, i8, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i11 |= 24576;
            i6 = i2;
            if ((i11 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i11 & 1, z)) {
                continuation = null;
                if (i12 != 0) {
                    bool2 = null;
                }
                if (i5 != 0) {
                    i9 = 450;
                } else {
                    i9 = i6;
                }
                context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                zH = wceVar.h(context);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (zH) {
                    objO0 = q(R.drawable.scrim_top_left, context);
                    wceVar.R0(objO0);
                } else {
                    objO0 = q(R.drawable.scrim_top_left, context);
                    wceVar.R0(objO0);
                }
                l61Var = (l61) objO0;
                zH2 = wceVar.h(context);
                objO1 = wceVar.o0();
                if (zH2) {
                    objO1 = q(R.drawable.scrim_top_right, context);
                    wceVar.R0(objO1);
                } else {
                    objO1 = q(R.drawable.scrim_top_right, context);
                    wceVar.R0(objO1);
                }
                l61Var2 = (l61) objO1;
                zH3 = wceVar.h(context);
                objO2 = wceVar.o0();
                if (zH3) {
                    objO2 = q(R.drawable.scrim_bottom_right, context);
                    wceVar.R0(objO2);
                } else {
                    objO2 = q(R.drawable.scrim_bottom_right, context);
                    wceVar.R0(objO2);
                }
                l61Var3 = (l61) objO2;
                zH4 = wceVar.h(context);
                objO3 = wceVar.o0();
                if (zH4) {
                    objO3 = q(R.drawable.scrim_bottom_left, context);
                    wceVar.R0(objO3);
                } else {
                    objO3 = q(R.drawable.scrim_bottom_left, context);
                    wceVar.R0(objO3);
                }
                l61Var4 = (l61) objO3;
                Configuration configuration2 = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
                bx9 bx9Var2 = lm5.h;
                float fB2 = configuration2.screenHeightDp * ((j39) wceVar.n(bx9Var2)).b();
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    if (Intrinsics.f(bool2, Boolean.TRUE)) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    objO4 = cn3.a(f4);
                    wceVar.R0(objO4);
                }
                hb1Var = (hb1) objO4;
                if ((i11 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zJ2 = z2 | wceVar.j(hb1Var);
                if ((57344 & i11) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zJ2 | z3;
                objO5 = wceVar.o0();
                if (z4) {
                    hb1Var2 = hb1Var;
                    Boolean bool5 = bool2;
                    objO5 = new x72((Object) bool5, (Object) hb1Var2, i9, continuation, (byte) 2);
                    bool3 = bool5;
                    wceVar.R0(objO5);
                } else {
                    hb1Var2 = hb1Var;
                    Boolean bool6 = bool2;
                    objO5 = new x72((Object) bool6, (Object) hb1Var2, i9, continuation, (byte) 2);
                    bool3 = bool6;
                    wceVar.R0(objO5);
                }
                isg.k(wceVar, bool3, (Function2) objO5);
                fFloatValue = ((Number) hb1Var2.e()).floatValue();
                o7l o7lVarD2 = phw.d(l7l.b, 1.0f);
                objO6 = wceVar.o0();
                if (objO6 == pk5Var) {
                    objO6 = new gq3((byte) 16);
                    wceVar.R0(objO6);
                }
                o7l o7lVarZ2 = ln1.Z(o7lVarD2, (Function1) objO6);
                if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zE = z5 | ((i11 & 896) == 256) | wceVar.e(fFloatValue) | wceVar.j(l61Var) | wceVar.j(l61Var2) | wceVar.j(l61Var4) | wceVar.j(l61Var3);
                objO7 = wceVar.o0();
                if (zE) {
                    i10 = 0;
                    Function1 function2 = new Function1() { // from class: q44
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            jt3 jt3Var = (jt3) obj;
                            jt3Var.getClass();
                            final float fB3 = jt3Var.b() * 16.0f;
                            final float fB4 = jt3Var.b() * f2;
                            final float fB5 = jt3Var.b() * f3;
                            final float fB6 = jt3Var.b() * 30.0f;
                            final float f5 = fFloatValue;
                            final l61 l61Var5 = l61Var;
                            final l61 l61Var6 = l61Var2;
                            final l61 l61Var7 = l61Var4;
                            final l61 l61Var8 = l61Var3;
                            return jt3Var.c(new Function1() { // from class: s44
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    float f6;
                                    float f7;
                                    dvh dvhVar = (dvh) obj2;
                                    dvhVar.getClass();
                                    dvhVar.a();
                                    m74 m74Var = dvhVar.b;
                                    float f8 = f5;
                                    float f9 = fB3;
                                    float f10 = (1.0f - f8) * f9;
                                    float f11 = fB4;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9 - f10)) << 32) | (((long) Float.floatToRawIntBits(f11 - f10)) & 4294967295L);
                                    float f12 = fB5;
                                    float f13 = (f10 * 2.0f) + f12;
                                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                                    float fV = p45.V(0.3f, 1.0f, f8);
                                    long j2 = vz4.e;
                                    float f14 = fB6;
                                    dvh dvhVar2 = dvhVar;
                                    yr9.t0(dvhVar2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), null, 0.0f, SyslogConstants.LOG_ALERT);
                                    l61 l61Var9 = l61Var5;
                                    if (l61Var9 != null) {
                                        f7 = fV;
                                        uwm.g(f8, dvhVar2, f7, l61Var9, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L));
                                        f6 = f8;
                                        dvhVar2 = dvhVar2;
                                    } else {
                                        f6 = f8;
                                        f7 = fV;
                                    }
                                    l61 l61Var10 = l61Var6;
                                    if (l61Var10 != null) {
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                        Bitmap bitmap = l61Var10.a;
                                        float f15 = f6;
                                        dvh dvhVar3 = dvhVar2;
                                        uwm.g(f15, dvhVar3, f7, l61Var10, (((long) Float.floatToRawIntBits((fIntBitsToFloat - bitmap.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap.getWidth()) << 32));
                                        f6 = f15;
                                        dvhVar2 = dvhVar3;
                                    }
                                    l61 l61Var11 = l61Var7;
                                    if (l61Var11 != null) {
                                        float f16 = f11 + f12;
                                        Bitmap bitmap2 = l61Var11.a;
                                        float height = f16 - bitmap2.getHeight();
                                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(f9);
                                        float f17 = f6;
                                        dvh dvhVar4 = dvhVar2;
                                        uwm.g(f17, dvhVar4, f7, l61Var11, (((long) Float.floatToRawIntBits(height)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (((long) Float.floatToRawIntBits((f16 + f9) - bitmap2.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
                                        f6 = f17;
                                        dvhVar2 = dvhVar4;
                                    }
                                    l61 l61Var12 = l61Var8;
                                    if (l61Var12 != null) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                        Bitmap bitmap3 = l61Var12.a;
                                        float f18 = f11 + f12;
                                        float f19 = f6;
                                        uwm.g(f19, dvhVar2, f7, l61Var12, (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - bitmap3.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f18 - bitmap3.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap3.getWidth())) << 32) | (((long) Float.floatToRawIntBits((f18 + f9) - bitmap3.getHeight())) & 4294967295L));
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                    };
                    wceVar.R0(function2);
                    objO7 = function2;
                } else {
                    i10 = 0;
                    Function1 function3 = new Function1() { // from class: q44
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            jt3 jt3Var = (jt3) obj;
                            jt3Var.getClass();
                            final float fB3 = jt3Var.b() * 16.0f;
                            final float fB4 = jt3Var.b() * f2;
                            final float fB5 = jt3Var.b() * f3;
                            final float fB6 = jt3Var.b() * 30.0f;
                            final float f5 = fFloatValue;
                            final l61 l61Var5 = l61Var;
                            final l61 l61Var6 = l61Var2;
                            final l61 l61Var7 = l61Var4;
                            final l61 l61Var8 = l61Var3;
                            return jt3Var.c(new Function1() { // from class: s44
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    float f6;
                                    float f7;
                                    dvh dvhVar = (dvh) obj2;
                                    dvhVar.getClass();
                                    dvhVar.a();
                                    m74 m74Var = dvhVar.b;
                                    float f8 = f5;
                                    float f9 = fB3;
                                    float f10 = (1.0f - f8) * f9;
                                    float f11 = fB4;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9 - f10)) << 32) | (((long) Float.floatToRawIntBits(f11 - f10)) & 4294967295L);
                                    float f12 = fB5;
                                    float f13 = (f10 * 2.0f) + f12;
                                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                                    float fV = p45.V(0.3f, 1.0f, f8);
                                    long j2 = vz4.e;
                                    float f14 = fB6;
                                    dvh dvhVar2 = dvhVar;
                                    yr9.t0(dvhVar2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), null, 0.0f, SyslogConstants.LOG_ALERT);
                                    l61 l61Var9 = l61Var5;
                                    if (l61Var9 != null) {
                                        f7 = fV;
                                        uwm.g(f8, dvhVar2, f7, l61Var9, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L));
                                        f6 = f8;
                                        dvhVar2 = dvhVar2;
                                    } else {
                                        f6 = f8;
                                        f7 = fV;
                                    }
                                    l61 l61Var10 = l61Var6;
                                    if (l61Var10 != null) {
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                        Bitmap bitmap = l61Var10.a;
                                        float f15 = f6;
                                        dvh dvhVar3 = dvhVar2;
                                        uwm.g(f15, dvhVar3, f7, l61Var10, (((long) Float.floatToRawIntBits((fIntBitsToFloat - bitmap.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap.getWidth()) << 32));
                                        f6 = f15;
                                        dvhVar2 = dvhVar3;
                                    }
                                    l61 l61Var11 = l61Var7;
                                    if (l61Var11 != null) {
                                        float f16 = f11 + f12;
                                        Bitmap bitmap2 = l61Var11.a;
                                        float height = f16 - bitmap2.getHeight();
                                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(f9);
                                        float f17 = f6;
                                        dvh dvhVar4 = dvhVar2;
                                        uwm.g(f17, dvhVar4, f7, l61Var11, (((long) Float.floatToRawIntBits(height)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (((long) Float.floatToRawIntBits((f16 + f9) - bitmap2.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
                                        f6 = f17;
                                        dvhVar2 = dvhVar4;
                                    }
                                    l61 l61Var12 = l61Var8;
                                    if (l61Var12 != null) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                        Bitmap bitmap3 = l61Var12.a;
                                        float f18 = f11 + f12;
                                        float f19 = f6;
                                        uwm.g(f19, dvhVar2, f7, l61Var12, (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - bitmap3.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f18 - bitmap3.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap3.getWidth())) << 32) | (((long) Float.floatToRawIntBits((f18 + f9) - bitmap3.getHeight())) & 4294967295L));
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                    };
                    wceVar.R0(function3);
                    objO7 = function3;
                }
                o7l o7lVarY2 = yg8.y(o7lVarZ2, (Function1) objO7);
                mx8 mx8Var2 = zfx.a;
                x19 x19Var2 = x19.d;
                rj3.a(yg8.m(o7lVarY2, ofj.M(iz4.j(new vz4(vz4.c(x19Var2.d(wceVar), 0.3f)), new vz4(vz4.c(x19Var2.d(wceVar), 0.9f))), fB2 - ((j39) wceVar.n(bx9Var2)).x0(233.0f), 0.0f, 4), 0, 0.0f, 6), wceVar, i10);
                i8 = i9;
            } else {
                wceVar.w0();
                bool3 = bool2;
                i8 = i6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: r44
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        uwm.f(f2, f3, bool3, i8, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i11 |= 3072;
        bool2 = bool;
        i5 = i4 & 16;
        if (i5 != 0) {
            if ((i3 & 24576) == 0) {
                i6 = i2;
                if (wceVar.f(i6)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i11 |= i7;
            }
            if ((i11 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i11 & 1, z)) {
                continuation = null;
                if (i12 != 0) {
                    bool2 = null;
                }
                if (i5 != 0) {
                    i9 = 450;
                } else {
                    i9 = i6;
                }
                context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                zH = wceVar.h(context);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (zH) {
                    objO0 = q(R.drawable.scrim_top_left, context);
                    wceVar.R0(objO0);
                } else {
                    objO0 = q(R.drawable.scrim_top_left, context);
                    wceVar.R0(objO0);
                }
                l61Var = (l61) objO0;
                zH2 = wceVar.h(context);
                objO1 = wceVar.o0();
                if (zH2) {
                    objO1 = q(R.drawable.scrim_top_right, context);
                    wceVar.R0(objO1);
                } else {
                    objO1 = q(R.drawable.scrim_top_right, context);
                    wceVar.R0(objO1);
                }
                l61Var2 = (l61) objO1;
                zH3 = wceVar.h(context);
                objO2 = wceVar.o0();
                if (zH3) {
                    objO2 = q(R.drawable.scrim_bottom_right, context);
                    wceVar.R0(objO2);
                } else {
                    objO2 = q(R.drawable.scrim_bottom_right, context);
                    wceVar.R0(objO2);
                }
                l61Var3 = (l61) objO2;
                zH4 = wceVar.h(context);
                objO3 = wceVar.o0();
                if (zH4) {
                    objO3 = q(R.drawable.scrim_bottom_left, context);
                    wceVar.R0(objO3);
                } else {
                    objO3 = q(R.drawable.scrim_bottom_left, context);
                    wceVar.R0(objO3);
                }
                l61Var4 = (l61) objO3;
                Configuration configuration3 = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
                bx9 bx9Var3 = lm5.h;
                float fB3 = configuration3.screenHeightDp * ((j39) wceVar.n(bx9Var3)).b();
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    if (Intrinsics.f(bool2, Boolean.TRUE)) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    objO4 = cn3.a(f4);
                    wceVar.R0(objO4);
                }
                hb1Var = (hb1) objO4;
                if ((i11 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zJ3 = z2 | wceVar.j(hb1Var);
                if ((57344 & i11) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zJ3 | z3;
                objO5 = wceVar.o0();
                if (z4) {
                    hb1Var2 = hb1Var;
                    Boolean bool7 = bool2;
                    objO5 = new x72((Object) bool7, (Object) hb1Var2, i9, continuation, (byte) 2);
                    bool3 = bool7;
                    wceVar.R0(objO5);
                } else {
                    hb1Var2 = hb1Var;
                    Boolean bool8 = bool2;
                    objO5 = new x72((Object) bool8, (Object) hb1Var2, i9, continuation, (byte) 2);
                    bool3 = bool8;
                    wceVar.R0(objO5);
                }
                isg.k(wceVar, bool3, (Function2) objO5);
                fFloatValue = ((Number) hb1Var2.e()).floatValue();
                o7l o7lVarD3 = phw.d(l7l.b, 1.0f);
                objO6 = wceVar.o0();
                if (objO6 == pk5Var) {
                    objO6 = new gq3((byte) 16);
                    wceVar.R0(objO6);
                }
                o7l o7lVarZ3 = ln1.Z(o7lVarD3, (Function1) objO6);
                if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zE = z5 | ((i11 & 896) == 256) | wceVar.e(fFloatValue) | wceVar.j(l61Var) | wceVar.j(l61Var2) | wceVar.j(l61Var4) | wceVar.j(l61Var3);
                objO7 = wceVar.o0();
                if (zE) {
                    i10 = 0;
                    Function1 function4 = new Function1() { // from class: q44
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            jt3 jt3Var = (jt3) obj;
                            jt3Var.getClass();
                            final float fB4 = jt3Var.b() * 16.0f;
                            final float fB5 = jt3Var.b() * f2;
                            final float fB6 = jt3Var.b() * f3;
                            final float fB7 = jt3Var.b() * 30.0f;
                            final float f5 = fFloatValue;
                            final l61 l61Var5 = l61Var;
                            final l61 l61Var6 = l61Var2;
                            final l61 l61Var7 = l61Var4;
                            final l61 l61Var8 = l61Var3;
                            return jt3Var.c(new Function1() { // from class: s44
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    float f6;
                                    float f7;
                                    dvh dvhVar = (dvh) obj2;
                                    dvhVar.getClass();
                                    dvhVar.a();
                                    m74 m74Var = dvhVar.b;
                                    float f8 = f5;
                                    float f9 = fB4;
                                    float f10 = (1.0f - f8) * f9;
                                    float f11 = fB5;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9 - f10)) << 32) | (((long) Float.floatToRawIntBits(f11 - f10)) & 4294967295L);
                                    float f12 = fB6;
                                    float f13 = (f10 * 2.0f) + f12;
                                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                                    float fV = p45.V(0.3f, 1.0f, f8);
                                    long j2 = vz4.e;
                                    float f14 = fB7;
                                    dvh dvhVar2 = dvhVar;
                                    yr9.t0(dvhVar2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), null, 0.0f, SyslogConstants.LOG_ALERT);
                                    l61 l61Var9 = l61Var5;
                                    if (l61Var9 != null) {
                                        f7 = fV;
                                        uwm.g(f8, dvhVar2, f7, l61Var9, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L));
                                        f6 = f8;
                                        dvhVar2 = dvhVar2;
                                    } else {
                                        f6 = f8;
                                        f7 = fV;
                                    }
                                    l61 l61Var10 = l61Var6;
                                    if (l61Var10 != null) {
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                        Bitmap bitmap = l61Var10.a;
                                        float f15 = f6;
                                        dvh dvhVar3 = dvhVar2;
                                        uwm.g(f15, dvhVar3, f7, l61Var10, (((long) Float.floatToRawIntBits((fIntBitsToFloat - bitmap.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap.getWidth()) << 32));
                                        f6 = f15;
                                        dvhVar2 = dvhVar3;
                                    }
                                    l61 l61Var11 = l61Var7;
                                    if (l61Var11 != null) {
                                        float f16 = f11 + f12;
                                        Bitmap bitmap2 = l61Var11.a;
                                        float height = f16 - bitmap2.getHeight();
                                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(f9);
                                        float f17 = f6;
                                        dvh dvhVar4 = dvhVar2;
                                        uwm.g(f17, dvhVar4, f7, l61Var11, (((long) Float.floatToRawIntBits(height)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (((long) Float.floatToRawIntBits((f16 + f9) - bitmap2.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
                                        f6 = f17;
                                        dvhVar2 = dvhVar4;
                                    }
                                    l61 l61Var12 = l61Var8;
                                    if (l61Var12 != null) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                        Bitmap bitmap3 = l61Var12.a;
                                        float f18 = f11 + f12;
                                        float f19 = f6;
                                        uwm.g(f19, dvhVar2, f7, l61Var12, (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - bitmap3.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f18 - bitmap3.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap3.getWidth())) << 32) | (((long) Float.floatToRawIntBits((f18 + f9) - bitmap3.getHeight())) & 4294967295L));
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                    };
                    wceVar.R0(function4);
                    objO7 = function4;
                } else {
                    i10 = 0;
                    Function1 function5 = new Function1() { // from class: q44
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            jt3 jt3Var = (jt3) obj;
                            jt3Var.getClass();
                            final float fB4 = jt3Var.b() * 16.0f;
                            final float fB5 = jt3Var.b() * f2;
                            final float fB6 = jt3Var.b() * f3;
                            final float fB7 = jt3Var.b() * 30.0f;
                            final float f5 = fFloatValue;
                            final l61 l61Var5 = l61Var;
                            final l61 l61Var6 = l61Var2;
                            final l61 l61Var7 = l61Var4;
                            final l61 l61Var8 = l61Var3;
                            return jt3Var.c(new Function1() { // from class: s44
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    float f6;
                                    float f7;
                                    dvh dvhVar = (dvh) obj2;
                                    dvhVar.getClass();
                                    dvhVar.a();
                                    m74 m74Var = dvhVar.b;
                                    float f8 = f5;
                                    float f9 = fB4;
                                    float f10 = (1.0f - f8) * f9;
                                    float f11 = fB5;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9 - f10)) << 32) | (((long) Float.floatToRawIntBits(f11 - f10)) & 4294967295L);
                                    float f12 = fB6;
                                    float f13 = (f10 * 2.0f) + f12;
                                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                                    float fV = p45.V(0.3f, 1.0f, f8);
                                    long j2 = vz4.e;
                                    float f14 = fB7;
                                    dvh dvhVar2 = dvhVar;
                                    yr9.t0(dvhVar2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), null, 0.0f, SyslogConstants.LOG_ALERT);
                                    l61 l61Var9 = l61Var5;
                                    if (l61Var9 != null) {
                                        f7 = fV;
                                        uwm.g(f8, dvhVar2, f7, l61Var9, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L));
                                        f6 = f8;
                                        dvhVar2 = dvhVar2;
                                    } else {
                                        f6 = f8;
                                        f7 = fV;
                                    }
                                    l61 l61Var10 = l61Var6;
                                    if (l61Var10 != null) {
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                        Bitmap bitmap = l61Var10.a;
                                        float f15 = f6;
                                        dvh dvhVar3 = dvhVar2;
                                        uwm.g(f15, dvhVar3, f7, l61Var10, (((long) Float.floatToRawIntBits((fIntBitsToFloat - bitmap.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap.getWidth()) << 32));
                                        f6 = f15;
                                        dvhVar2 = dvhVar3;
                                    }
                                    l61 l61Var11 = l61Var7;
                                    if (l61Var11 != null) {
                                        float f16 = f11 + f12;
                                        Bitmap bitmap2 = l61Var11.a;
                                        float height = f16 - bitmap2.getHeight();
                                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(f9);
                                        float f17 = f6;
                                        dvh dvhVar4 = dvhVar2;
                                        uwm.g(f17, dvhVar4, f7, l61Var11, (((long) Float.floatToRawIntBits(height)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (((long) Float.floatToRawIntBits((f16 + f9) - bitmap2.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
                                        f6 = f17;
                                        dvhVar2 = dvhVar4;
                                    }
                                    l61 l61Var12 = l61Var8;
                                    if (l61Var12 != null) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                        Bitmap bitmap3 = l61Var12.a;
                                        float f18 = f11 + f12;
                                        float f19 = f6;
                                        uwm.g(f19, dvhVar2, f7, l61Var12, (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - bitmap3.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f18 - bitmap3.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap3.getWidth())) << 32) | (((long) Float.floatToRawIntBits((f18 + f9) - bitmap3.getHeight())) & 4294967295L));
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                    };
                    wceVar.R0(function5);
                    objO7 = function5;
                }
                o7l o7lVarY3 = yg8.y(o7lVarZ3, (Function1) objO7);
                mx8 mx8Var3 = zfx.a;
                x19 x19Var3 = x19.d;
                rj3.a(yg8.m(o7lVarY3, ofj.M(iz4.j(new vz4(vz4.c(x19Var3.d(wceVar), 0.3f)), new vz4(vz4.c(x19Var3.d(wceVar), 0.9f))), fB3 - ((j39) wceVar.n(bx9Var3)).x0(233.0f), 0.0f, 4), 0, 0.0f, 6), wceVar, i10);
                i8 = i9;
            } else {
                wceVar.w0();
                bool3 = bool2;
                i8 = i6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: r44
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        uwm.f(f2, f3, bool3, i8, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i11 |= 24576;
        i6 = i2;
        if ((i11 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i11 & 1, z)) {
            continuation = null;
            if (i12 != 0) {
                bool2 = null;
            }
            if (i5 != 0) {
                i9 = 450;
            } else {
                i9 = i6;
            }
            context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            zH = wceVar.h(context);
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (zH) {
                objO0 = q(R.drawable.scrim_top_left, context);
                wceVar.R0(objO0);
            } else {
                objO0 = q(R.drawable.scrim_top_left, context);
                wceVar.R0(objO0);
            }
            l61Var = (l61) objO0;
            zH2 = wceVar.h(context);
            objO1 = wceVar.o0();
            if (zH2) {
                objO1 = q(R.drawable.scrim_top_right, context);
                wceVar.R0(objO1);
            } else {
                objO1 = q(R.drawable.scrim_top_right, context);
                wceVar.R0(objO1);
            }
            l61Var2 = (l61) objO1;
            zH3 = wceVar.h(context);
            objO2 = wceVar.o0();
            if (zH3) {
                objO2 = q(R.drawable.scrim_bottom_right, context);
                wceVar.R0(objO2);
            } else {
                objO2 = q(R.drawable.scrim_bottom_right, context);
                wceVar.R0(objO2);
            }
            l61Var3 = (l61) objO2;
            zH4 = wceVar.h(context);
            objO3 = wceVar.o0();
            if (zH4) {
                objO3 = q(R.drawable.scrim_bottom_left, context);
                wceVar.R0(objO3);
            } else {
                objO3 = q(R.drawable.scrim_bottom_left, context);
                wceVar.R0(objO3);
            }
            l61Var4 = (l61) objO3;
            Configuration configuration4 = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
            bx9 bx9Var4 = lm5.h;
            float fB4 = configuration4.screenHeightDp * ((j39) wceVar.n(bx9Var4)).b();
            objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                if (Intrinsics.f(bool2, Boolean.TRUE)) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                objO4 = cn3.a(f4);
                wceVar.R0(objO4);
            }
            hb1Var = (hb1) objO4;
            if ((i11 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zJ4 = z2 | wceVar.j(hb1Var);
            if ((57344 & i11) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zJ4 | z3;
            objO5 = wceVar.o0();
            if (z4) {
                hb1Var2 = hb1Var;
                Boolean bool9 = bool2;
                objO5 = new x72((Object) bool9, (Object) hb1Var2, i9, continuation, (byte) 2);
                bool3 = bool9;
                wceVar.R0(objO5);
            } else {
                hb1Var2 = hb1Var;
                Boolean bool10 = bool2;
                objO5 = new x72((Object) bool10, (Object) hb1Var2, i9, continuation, (byte) 2);
                bool3 = bool10;
                wceVar.R0(objO5);
            }
            isg.k(wceVar, bool3, (Function2) objO5);
            fFloatValue = ((Number) hb1Var2.e()).floatValue();
            o7l o7lVarD4 = phw.d(l7l.b, 1.0f);
            objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = new gq3((byte) 16);
                wceVar.R0(objO6);
            }
            o7l o7lVarZ4 = ln1.Z(o7lVarD4, (Function1) objO6);
            if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            zE = z5 | ((i11 & 896) == 256) | wceVar.e(fFloatValue) | wceVar.j(l61Var) | wceVar.j(l61Var2) | wceVar.j(l61Var4) | wceVar.j(l61Var3);
            objO7 = wceVar.o0();
            if (zE) {
                i10 = 0;
                Function1 function6 = new Function1() { // from class: q44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        jt3 jt3Var = (jt3) obj;
                        jt3Var.getClass();
                        final float fB5 = jt3Var.b() * 16.0f;
                        final float fB6 = jt3Var.b() * f2;
                        final float fB7 = jt3Var.b() * f3;
                        final float fB8 = jt3Var.b() * 30.0f;
                        final float f5 = fFloatValue;
                        final l61 l61Var5 = l61Var;
                        final l61 l61Var6 = l61Var2;
                        final l61 l61Var7 = l61Var4;
                        final l61 l61Var8 = l61Var3;
                        return jt3Var.c(new Function1() { // from class: s44
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                float f6;
                                float f7;
                                dvh dvhVar = (dvh) obj2;
                                dvhVar.getClass();
                                dvhVar.a();
                                m74 m74Var = dvhVar.b;
                                float f8 = f5;
                                float f9 = fB5;
                                float f10 = (1.0f - f8) * f9;
                                float f11 = fB6;
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9 - f10)) << 32) | (((long) Float.floatToRawIntBits(f11 - f10)) & 4294967295L);
                                float f12 = fB7;
                                float f13 = (f10 * 2.0f) + f12;
                                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                                float fV = p45.V(0.3f, 1.0f, f8);
                                long j2 = vz4.e;
                                float f14 = fB8;
                                dvh dvhVar2 = dvhVar;
                                yr9.t0(dvhVar2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), null, 0.0f, SyslogConstants.LOG_ALERT);
                                l61 l61Var9 = l61Var5;
                                if (l61Var9 != null) {
                                    f7 = fV;
                                    uwm.g(f8, dvhVar2, f7, l61Var9, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L));
                                    f6 = f8;
                                    dvhVar2 = dvhVar2;
                                } else {
                                    f6 = f8;
                                    f7 = fV;
                                }
                                l61 l61Var10 = l61Var6;
                                if (l61Var10 != null) {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                    Bitmap bitmap = l61Var10.a;
                                    float f15 = f6;
                                    dvh dvhVar3 = dvhVar2;
                                    uwm.g(f15, dvhVar3, f7, l61Var10, (((long) Float.floatToRawIntBits((fIntBitsToFloat - bitmap.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap.getWidth()) << 32));
                                    f6 = f15;
                                    dvhVar2 = dvhVar3;
                                }
                                l61 l61Var11 = l61Var7;
                                if (l61Var11 != null) {
                                    float f16 = f11 + f12;
                                    Bitmap bitmap2 = l61Var11.a;
                                    float height = f16 - bitmap2.getHeight();
                                    long jFloatToRawIntBits3 = Float.floatToRawIntBits(f9);
                                    float f17 = f6;
                                    dvh dvhVar4 = dvhVar2;
                                    uwm.g(f17, dvhVar4, f7, l61Var11, (((long) Float.floatToRawIntBits(height)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (((long) Float.floatToRawIntBits((f16 + f9) - bitmap2.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
                                    f6 = f17;
                                    dvhVar2 = dvhVar4;
                                }
                                l61 l61Var12 = l61Var8;
                                if (l61Var12 != null) {
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                    Bitmap bitmap3 = l61Var12.a;
                                    float f18 = f11 + f12;
                                    float f19 = f6;
                                    uwm.g(f19, dvhVar2, f7, l61Var12, (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - bitmap3.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f18 - bitmap3.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap3.getWidth())) << 32) | (((long) Float.floatToRawIntBits((f18 + f9) - bitmap3.getHeight())) & 4294967295L));
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                wceVar.R0(function6);
                objO7 = function6;
            } else {
                i10 = 0;
                Function1 function7 = new Function1() { // from class: q44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        jt3 jt3Var = (jt3) obj;
                        jt3Var.getClass();
                        final float fB5 = jt3Var.b() * 16.0f;
                        final float fB6 = jt3Var.b() * f2;
                        final float fB7 = jt3Var.b() * f3;
                        final float fB8 = jt3Var.b() * 30.0f;
                        final float f5 = fFloatValue;
                        final l61 l61Var5 = l61Var;
                        final l61 l61Var6 = l61Var2;
                        final l61 l61Var7 = l61Var4;
                        final l61 l61Var8 = l61Var3;
                        return jt3Var.c(new Function1() { // from class: s44
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                float f6;
                                float f7;
                                dvh dvhVar = (dvh) obj2;
                                dvhVar.getClass();
                                dvhVar.a();
                                m74 m74Var = dvhVar.b;
                                float f8 = f5;
                                float f9 = fB5;
                                float f10 = (1.0f - f8) * f9;
                                float f11 = fB6;
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9 - f10)) << 32) | (((long) Float.floatToRawIntBits(f11 - f10)) & 4294967295L);
                                float f12 = fB7;
                                float f13 = (f10 * 2.0f) + f12;
                                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                                float fV = p45.V(0.3f, 1.0f, f8);
                                long j2 = vz4.e;
                                float f14 = fB8;
                                dvh dvhVar2 = dvhVar;
                                yr9.t0(dvhVar2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), null, 0.0f, SyslogConstants.LOG_ALERT);
                                l61 l61Var9 = l61Var5;
                                if (l61Var9 != null) {
                                    f7 = fV;
                                    uwm.g(f8, dvhVar2, f7, l61Var9, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L));
                                    f6 = f8;
                                    dvhVar2 = dvhVar2;
                                } else {
                                    f6 = f8;
                                    f7 = fV;
                                }
                                l61 l61Var10 = l61Var6;
                                if (l61Var10 != null) {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                    Bitmap bitmap = l61Var10.a;
                                    float f15 = f6;
                                    dvh dvhVar3 = dvhVar2;
                                    uwm.g(f15, dvhVar3, f7, l61Var10, (((long) Float.floatToRawIntBits((fIntBitsToFloat - bitmap.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f11 - f9)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap.getWidth()) << 32));
                                    f6 = f15;
                                    dvhVar2 = dvhVar3;
                                }
                                l61 l61Var11 = l61Var7;
                                if (l61Var11 != null) {
                                    float f16 = f11 + f12;
                                    Bitmap bitmap2 = l61Var11.a;
                                    float height = f16 - bitmap2.getHeight();
                                    long jFloatToRawIntBits3 = Float.floatToRawIntBits(f9);
                                    float f17 = f6;
                                    dvh dvhVar4 = dvhVar2;
                                    uwm.g(f17, dvhVar4, f7, l61Var11, (((long) Float.floatToRawIntBits(height)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (((long) Float.floatToRawIntBits((f16 + f9) - bitmap2.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
                                    f6 = f17;
                                    dvhVar2 = dvhVar4;
                                }
                                l61 l61Var12 = l61Var8;
                                if (l61Var12 != null) {
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                                    Bitmap bitmap3 = l61Var12.a;
                                    float f18 = f11 + f12;
                                    float f19 = f6;
                                    uwm.g(f19, dvhVar2, f7, l61Var12, (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - bitmap3.getWidth()) - f9)) << 32) | (((long) Float.floatToRawIntBits(f18 - bitmap3.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - bitmap3.getWidth())) << 32) | (((long) Float.floatToRawIntBits((f18 + f9) - bitmap3.getHeight())) & 4294967295L));
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                wceVar.R0(function7);
                objO7 = function7;
            }
            o7l o7lVarY4 = yg8.y(o7lVarZ4, (Function1) objO7);
            mx8 mx8Var4 = zfx.a;
            x19 x19Var4 = x19.d;
            rj3.a(yg8.m(o7lVarY4, ofj.M(iz4.j(new vz4(vz4.c(x19Var4.d(wceVar), 0.3f)), new vz4(vz4.c(x19Var4.d(wceVar), 0.9f))), fB4 - ((j39) wceVar.n(bx9Var4)).x0(233.0f), 0.0f, 4), 0, 0.0f, 6), wceVar, i10);
            i8 = i9;
        } else {
            wceVar.w0();
            bool3 = bool2;
            i8 = i6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: r44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    uwm.f(f2, f3, bool3, i8, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(float f2, dvh dvhVar, float f3, l61 l61Var, long j2, long j3) {
        if (l61Var != null) {
            float fV = p45.V(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f2);
            float fV2 = p45.V(Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f2);
            yr9.j0(dvhVar, l61Var, (((long) Float.floatToRawIntBits(fV)) << 32) | (((long) Float.floatToRawIntBits(fV2)) & 4294967295L), f3, null, 56);
        }
    }

    public static final void h(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1981405257);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hct hctVar = hct.k;
            mx8 mx8Var = zfx.a;
            hctVar.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, b2);
        }
    }

    public static final void i(o89 o89Var, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o89Var.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1560499072);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o89Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function2) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            Unit unit = Unit.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = es6.d;
                wceVar.R0(objO0);
            }
            o7l o7lVarE = phw.e(owx.a(o7lVar, unit, (PointerInputEventHandler) objO0), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
            if (o89Var instanceof n89) {
                wceVar.F0(469783293);
                j((n89) o89Var, function1, function2, wceVar, i4 & 1022);
                wceVar.w(false);
            } else {
                if (!(o89Var instanceof m89)) {
                    throw yjx.p(wceVar, 469781251, false);
                }
                wceVar.F0(469790603);
                k(wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4(o89Var, function1, function2, o7lVar, i2, i3);
        }
    }

    public static final void j(n89 n89Var, Function1 function1, Function1 function2, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-835747875);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(n89Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function2) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            e250.c(ut3.G0(o7lVarE, y29.G, y29.E), null, false, szr.K(1181030983, wceVar, new pk(n89Var, function1, function2, (byte) 15)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) n89Var, (Object) function1, (Object) function2, i2, (byte) 28);
        }
    }

    public static final void k(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-230017372);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarE, y29.G, y29.E);
            idu iduVarA = hdu.a(new j42(y29.C, true, new e42(jy9.p, b2)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.F(phw.g(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 40.0f), 50.0f, false, wceVar, 48, 4);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.F(phw.g(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 40.0f), 50.0f, false, wceVar, 48, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, (byte) 8);
        }
    }

    public static final void l(Function0 function0, Function0 function1, boolean z, i1r i1rVar, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        i1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1470703383);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.f(i1rVar.ordinal()) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            idu iduVarA2 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlf.u.J(new bpy(R.string.map_layer_menu_switch_title_3d), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            wceVar = wceVar;
            evg evgVar = evg.t;
            boolean z2 = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new j6f(function1, function0, (byte) 0);
                wceVar.R0(objO0);
            }
            evgVar.j(z, (Function1) objO0, null, wceVar, (i3 >> 6) & 14, 4);
            wceVar.w(true);
            i1r.Companion.getClass();
            h1r.a(i1rVar).a(l7lVar, wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k6f(function0, function1, z, i1rVar, i2);
        }
    }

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
    public static final void m(ooh oohVar, aoh aohVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        ooh oohVar2;
        o7l o7lVar2;
        aohVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-69222736);
        byte b2 = 2;
        int i3 = i2 | (wceVar.h(oohVar) ? 4 : 2) | (wceVar.h(aohVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            ks ksVarL = doj.L(f7w.MidExpanded, wceVar, 0);
            WeakHashMap weakHashMap = p530.x;
            float fD = uq50.j(wsy.a(wceVar).g, wceVar).d();
            chg chgVar = chg.d;
            int i4 = i3 & 14;
            int i5 = i3 & 896;
            boolean zH = (i4 == 4) | wceVar.h(ksVarL) | (i5 == 256);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new ijd(oohVar, ksVarL, function0, (byte) 8);
                wceVar.R0(objO0);
            }
            Function0 function1 = (Function0) objO0;
            boolean zE = wceVar.e(fD);
            Object objO1 = wceVar.o0();
            if (zE || objO1 == pk5Var) {
                objO1 = new x48(fD, b2);
                wceVar.R0(objO1);
            }
            Function1 function2 = (Function1) objO1;
            boolean z = ((i3 & SyslogConstants.LOG_ALERT) == 32) | (i4 == 4);
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new loh(oohVar, aohVar, (byte) 1);
                wceVar.R0(objO2);
            }
            l7l l7lVar = l7l.b;
            chgVar.d(true, ksVarL, function1, l7lVar, null, null, null, function2, (Function1) objO2, wceVar, 3078, SyslogConstants.LOG_ALERT);
            boolean z2 = (i5 == 256) | (i4 == 4);
            Object objO3 = wceVar.o0();
            if (z2 || objO3 == pk5Var) {
                oohVar2 = oohVar;
                objO3 = new y2e((Object) oohVar2, (Object) function0, (byte) 22);
                wceVar.R0(objO3);
            } else {
                oohVar2 = oohVar;
            }
            yg8.b(0, 1, wceVar, (Function0) objO3, false);
            o7lVar2 = l7lVar;
        } else {
            oohVar2 = oohVar;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) oohVar2, (Object) aohVar, (Object) function0, (Object) o7lVar2, i2, (byte) 7);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (defpackage.p45.v(r9, r1, kotlin.jvm.internal.Intrinsics.f(r7, r2) ? r0.getWidth() : defpackage.i.d(r7.a, r8), kotlin.jvm.internal.Intrinsics.f(r7, r2) ? r0.getHeight() : defpackage.i.d(r7.b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap n(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, defpackage.dhw r7, defpackage.xtu r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uwm.n(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, dhw, xtu, boolean):android.graphics.Bitmap");
    }

    public static final void o(ViewGroup viewGroup, w1 w1Var) {
        if (viewGroup instanceof FragmentContainerView) {
            w1Var.invoke(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.getClass();
            if (childAt instanceof ViewGroup) {
                o((ViewGroup) childAt, w1Var);
            }
        }
    }

    public static final Object p(lwo lwoVar, int i2) {
        if (i2 < 0 || i2 >= lwoVar.f()) {
            bwm.j(lwoVar.f(), fbu.o(i2, "Index: ", ", Size: "));
            return null;
        }
        int i3 = i2 - lwoVar.c;
        if (i3 < 0 || i3 >= lwoVar.b) {
            return null;
        }
        return lwoVar.c(i3);
    }

    public static final l61 q(int i2, Context context) {
        Drawable drawable = context.getDrawable(i2);
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap();
        }
        Canvas canvas = new Canvas();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        canvas.setBitmap(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return new l61(bitmapCreateBitmap);
    }

    public static final float r(Layout layout, int i2, Paint paint) {
        float lineLeft = layout.getLineLeft(i2);
        ThreadLocal threadLocal = gny.a;
        if (layout.getEllipsisCount(i2) <= 0 || layout.getParagraphDirection(i2) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment == null ? -1 : gig.a[paragraphAlignment.ordinal()]) == 1) {
            return cy3.a(layout.getWidth(), fMeasureText, 2.0f, Math.abs(lineLeft));
        }
        return (layout.getWidth() - fMeasureText) + Math.abs(lineLeft);
    }

    public static /* synthetic */ float s(Layout layout, int i2) {
        return r(layout, i2, layout.getPaint());
    }

    public static final float t(Layout layout, int i2, Paint paint) {
        float width;
        float width2;
        if (!gny.i(layout, i2)) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i2) != -1 || layout.getWidth() >= layout.getLineRight(i2)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i2) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment != null ? gig.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static /* synthetic */ float u(Layout layout, int i2) {
        return t(layout, i2, layout.getPaint());
    }

    public static final String v(myb mybVar) {
        cyb cybVar = mybVar.a0;
        byb bybVar = cybVar != null ? cybVar.a : null;
        String str = bybVar != null ? bybVar.a : null;
        if (str != null && str.length() != 0 && !Intrinsics.f(bybVar.b, "none")) {
            return c.q(c.q(str, "<em>", "<b>", false), "</em>", "</b>", false);
        }
        String str2 = mybVar.d;
        return str2 == null ? "" : str2;
    }

    public static r7 w() {
        r7 r7Var = r7.e;
        if (r7Var != null) {
            return r7Var;
        }
        r7 r7Var2 = new r7((byte) 0);
        new Rect();
        r7.e = r7Var2;
        return r7Var2;
    }

    public static axa x(JSONObject jSONObject) throws JSONException {
        int length;
        jSONObject.getClass();
        String string = jSONObject.getString("event_name");
        String string2 = jSONObject.getString("method");
        string2.getClass();
        Locale locale = Locale.ENGLISH;
        locale.getClass();
        String upperCase = string2.toUpperCase(locale);
        upperCase.getClass();
        zwa zwaVarValueOf = zwa.valueOf(upperCase);
        String string3 = jSONObject.getString("event_type");
        string3.getClass();
        String upperCase2 = string3.toUpperCase(locale);
        upperCase2.getClass();
        ywa ywaVarValueOf = ywa.valueOf(upperCase2);
        String string4 = jSONObject.getString("app_version");
        JSONArray jSONArray = jSONObject.getJSONArray("path");
        ArrayList arrayList = new ArrayList();
        int length2 = jSONArray.length();
        if (length2 > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                jSONObject2.getClass();
                arrayList.add(new rqp(jSONObject2));
                if (i3 >= length2) {
                    break;
                }
                i2 = i3;
            }
        }
        String strOptString = jSONObject.optString("path_type", "absolute");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
        int i4 = 0;
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            while (true) {
                int i5 = i4 + 1;
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i4);
                jSONObject3.getClass();
                arrayList2.add(new t2p(jSONObject3));
                if (i5 >= length) {
                    break;
                }
                i4 = i5;
            }
        }
        String strOptString2 = jSONObject.optString("component_id");
        String strOptString3 = jSONObject.optString("activity_name");
        string.getClass();
        string4.getClass();
        strOptString2.getClass();
        strOptString.getClass();
        strOptString3.getClass();
        return new axa(string, zwaVarValueOf, ywaVarValueOf, string4, arrayList, arrayList2, strOptString2, strOptString, strOptString3);
    }

    public static final ubh y(xjh xjhVar) {
        xjhVar.getClass();
        gkh gkhVar = ubh.c;
        gkhVar.getClass();
        return (ubh) u8o.N(xjhVar.s, gkhVar);
    }

    public static final wch z(lkh lkhVar) {
        lkhVar.getClass();
        gkh gkhVar = wch.g;
        gkhVar.getClass();
        return (wch) u8o.N(lkhVar.p, gkhVar);
    }
}
