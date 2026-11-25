package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.method.TextKeyListener;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c8j {
    public static Boolean a;

    public static final boolean A(ggz ggzVar) {
        if (ggzVar == null) {
            return false;
        }
        cn cnVarL0 = l0(ggzVar);
        switch (cnVarL0 == null ? -1 : tdz.a[cnVarL0.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public static final Locale B(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (Intrinsics.f(localeForLanguageTag.toLanguageTag(), "und")) {
            System.err.println("The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }

    public static final List D(flr flrVar, p410 p410Var) {
        flrVar.getClass();
        p410Var.getClass();
        List arrayList = flrVar.n;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List list = flrVar.o;
            list.getClass();
            List<Integer> list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(p410Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    public static final List E(xlr xlrVar, p410 p410Var) {
        xlrVar.getClass();
        p410Var.getClass();
        List arrayList = xlrVar.m;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List list = xlrVar.n;
            list.getClass();
            List<Integer> list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(p410Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    public static final List F(emr emrVar, p410 p410Var) {
        emrVar.getClass();
        p410Var.getClass();
        List arrayList = emrVar.m;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List list = emrVar.n;
            list.getClass();
            List<Integer> list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(p410Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    public static Object[] G(int i, int i2, Object[] objArr, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i, i2, objArr2.getClass());
    }

    public static ObjectAnimator H(View view, fq00 fq00Var, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, bxf bxfVar) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) fq00Var.b.getTag(R.id.transition_position);
        if (iArr != null) {
            f = (iArr[0] - i) + translationX;
            f2 = (iArr[1] - i2) + translationY;
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
        if (f == f3 && f2 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f2, f4));
        jq00 jq00Var = new jq00(view, fq00Var.b, translationX, translationY);
        bxfVar.a(jq00Var);
        objectAnimatorOfPropertyValuesHolder.addListener(jq00Var);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static final pmr I(rmr rmrVar, p410 p410Var) {
        p410Var.getClass();
        int i = rmrVar.d;
        if ((i & 16) == 16) {
            pmr pmrVar = rmrVar.j;
            pmrVar.getClass();
            return pmrVar;
        }
        if ((i & 32) == 32) {
            return p410Var.b(rmrVar.k);
        }
        k530.f("No expandedType in ProtoBuf.TypeAlias");
        return null;
    }

    public static final pmr J(pmr pmrVar, p410 p410Var) {
        pmrVar.getClass();
        p410Var.getClass();
        int i = pmrVar.d;
        if ((i & 4) == 4) {
            return pmrVar.h;
        }
        if ((i & 8) == 8) {
            return p410Var.b(pmrVar.i);
        }
        return null;
    }

    public static final void K(TextInputEditText textInputEditText) {
        textInputEditText.getClass();
        textInputEditText.requestFocus();
        if (!textInputEditText.hasWindowFocus()) {
            textInputEditText.getViewTreeObserver().addOnWindowFocusChangeListener(new gmy(textInputEditText));
        } else if (textInputEditText.isFocused()) {
            textInputEditText.post(new ovx(textInputEditText, (byte) 4));
        }
    }

    public static final f600 L(String str, rk5 rk5Var) {
        f600 f600Var;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.F0(1042986201);
        if (str.equals(new bpy(R.string.trail_difficulty_easy).c(wceVar, 0))) {
            f600Var = b600.f;
        } else if (str.equals(new bpy(R.string.trail_difficulty_medium).c(wceVar, 0))) {
            f600Var = d600.f;
        } else if (str.equals(new bpy(R.string.trail_difficulty_hard).c(wceVar, 0))) {
            f600Var = c600.f;
        } else {
            f600Var = str.equals(new bpy(R.string.trail_difficulty_strenuous).c(wceVar, 0)) ? e600.f : b600.f;
        }
        wceVar.w(false);
        return f600Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final vmh M(vmh vmhVar) {
        vmhVar.getClass();
        if (vmhVar instanceof w410) {
            return ((w410) vmhVar).D();
        }
        return null;
    }

    public static final Type[] N(Constructor constructor) {
        Class declaringClass = constructor.getDeclaringClass();
        Class<?> declaringClass2 = declaringClass.getDeclaringClass();
        if (declaringClass2 == null || Modifier.isStatic(declaringClass.getModifiers())) {
            declaringClass2 = null;
        }
        if (declaringClass2 == null) {
            return O(constructor);
        }
        lb1 lb1Var = new lb1(2);
        lb1Var.c(declaringClass2);
        lb1Var.g(O(constructor));
        ArrayList arrayList = lb1Var.b;
        return (Type[]) arrayList.toArray(new Type[arrayList.size()]);
    }

    public static final Type[] O(Constructor constructor) {
        Collection collectionC;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        if (genericParameterTypes.length == constructor.getParameterTypes().length) {
            Class declaringClass = constructor.getDeclaringClass();
            if (!Modifier.isStatic(declaringClass.getModifiers()) && declaringClass.getDeclaringClass() != null) {
                genericParameterTypes.getClass();
                int length = genericParameterTypes.length - 1;
                if (length < 0) {
                    length = 0;
                }
                if (length < 0) {
                    wg3.l(d6e.h(length, "Requested element count ", " is less than zero."));
                    collectionC = null;
                } else if (length == 0) {
                    collectionC = y9a.b;
                } else {
                    int length2 = genericParameterTypes.length;
                    if (length >= length2) {
                        collectionC = w52.X(genericParameterTypes);
                    } else {
                        collectionC = length == 1 ? a.c(genericParameterTypes[length2 - 1]) : t52.c(t52.k(length2 - length, length2, genericParameterTypes));
                    }
                }
                return (Type[]) collectionC.toArray(new Type[0]);
            }
        }
        return genericParameterTypes;
    }

    public static String P(String str, leo leoVar) {
        return str + "_" + leoVar;
    }

    public static final boolean Q(xlr xlrVar) {
        int i = xlrVar.d;
        return (i & 32) == 32 || (i & 64) == 64;
    }

    public static final boolean R(emr emrVar) {
        int i = emrVar.d;
        return (i & 32) == 32 || (i & 64) == 64;
    }

    public static final void S(Fragment fragment) {
        q qVarRequireActivity = fragment.requireActivity();
        qVarRequireActivity.getClass();
        View viewRequireView = fragment.requireView();
        viewRequireView.getClass();
        Object systemService = qVarRequireActivity.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(viewRequireView.getWindowToken(), 0);
        }
    }

    public static final od10 T(od10 od10Var, vmh vmhVar) {
        od10Var.getClass();
        vmhVar.getClass();
        return r0(od10Var, M(vmhVar));
    }

    public static final od10 U(od10 od10Var, od10 od10Var2, xef xefVar) {
        od10Var.getClass();
        od10Var2.getClass();
        vmh vmhVarM = M(od10Var2);
        return r0(od10Var, vmhVarM != null ? (vmh) xefVar.invoke(vmhVarM) : null);
    }

    public static final uou V(long j, long j2) {
        return j > 0 ? new uou(tou.LocalMap, j) : new uou(tou.RemoteMap, j2);
    }

    public static Object[] W(int i, Object[] objArr) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i);
    }

    public static final pmr X(pmr pmrVar, p410 p410Var) {
        pmrVar.getClass();
        p410Var.getClass();
        int i = pmrVar.d;
        if ((i & 256) == 256) {
            return pmrVar.n;
        }
        if ((i & 512) == 512) {
            return p410Var.b(pmrVar.o);
        }
        return null;
    }

    public static final int Y(ssw sswVar, ByteBuffer byteBuffer) {
        sswVar.getClass();
        byteBuffer.getClass();
        if (sswVar.getBuffer().d == 0) {
            sswVar.request(8192L);
            if (sswVar.getBuffer().d == 0) {
                return -1;
            }
        }
        em3 buffer = sswVar.getBuffer();
        buffer.getClass();
        if (buffer.x0()) {
            return -1;
        }
        if (buffer.x0()) {
            k530.l("Buffer is empty");
            return 0;
        }
        obv obvVar = buffer.b;
        obvVar.getClass();
        byte[] bArr = obvVar.a;
        int i = obvVar.b;
        int iMin = Math.min(byteBuffer.remaining(), obvVar.c - i);
        byteBuffer.put(bArr, i, iMin);
        if (iMin == 0) {
            return iMin;
        }
        if (iMin < 0) {
            k530.f("Returned negative read bytes count");
            return 0;
        }
        if (iMin <= obvVar.b()) {
            buffer.skip(iMin);
            return iMin;
        }
        k530.f("Returned too many bytes");
        return 0;
    }

    public static int Z(xb4 xb4Var, int i, int i2, int i3) {
        ln1.w(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        ta20.z(ta20.z(i4, i5), 1 << i3);
        if (xb4Var.b() < i) {
            return -1;
        }
        int iG = xb4Var.g(i);
        if (iG == i4) {
            if (xb4Var.b() < i2) {
                return -1;
            }
            int iG2 = xb4Var.g(i2);
            iG += iG2;
            if (iG2 == i5) {
                if (xb4Var.b() < i3) {
                    return -1;
                }
                return xb4Var.g(i3) + iG;
            }
        }
        return iG;
    }

    public static final void a(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2088785692);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarG = phw.g(hzg.i(l7l.b, pwt.b(yg8.w(wceVar, R.dimen.space_8))), yg8.w(wceVar, R.dimen.space_64));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = jq6.n(1.0f, yg8.n(o7lVarG, ry8.d.d(wceVar), bb20.k), true);
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str;
            p45.c(pcgVar.a(), uq50.d0(wceVar, R.string.observation_alternate_image_content_description), o7lVarN, null, ofj.g, wceVar, 1572864, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 14);
        }
    }

    public static final pmr a0(xlr xlrVar, p410 p410Var) {
        xlrVar.getClass();
        p410Var.getClass();
        int i = xlrVar.d;
        if ((i & 32) == 32) {
            return xlrVar.k;
        }
        if ((i & 64) == 64) {
            return p410Var.b(xlrVar.l);
        }
        return null;
    }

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
    public static final void b(y0k y0kVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        gjk gjkVar = gjk.k;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1105456384);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(y0kVar) : wceVar.j(y0kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            function1 = function0;
            wceVar.w0();
        } else if (y0kVar == null) {
            wceVar.F0(-1486646268);
            wceVar.w(false);
            function1 = function0;
        } else if (y0kVar instanceof w0k) {
            wceVar.F0(-1486656440);
            function1 = function0;
            gjkVar.p0((w0k) y0kVar, function1, function0, wceVar, (i2 & 14) | 3072 | (i2 & SyslogConstants.LOG_ALERT) | ((i2 << 3) & 896));
            wceVar.w(false);
        } else {
            function1 = function0;
            if (!(y0kVar instanceof x0k)) {
                throw yjx.p(wceVar, -1486658662, false);
            }
            wceVar.F0(-1486649730);
            gjkVar.w0((x0k) y0kVar, function1, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 384 | (i2 & 14));
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(y0kVar, function1, i, (byte) 12);
        }
    }

    public static final pmr b0(emr emrVar, p410 p410Var) {
        emrVar.getClass();
        p410Var.getClass();
        int i = emrVar.d;
        if ((i & 32) == 32) {
            return emrVar.k;
        }
        if ((i & 64) == 64) {
            return p410Var.b(emrVar.l);
        }
        return null;
    }

    public static final void c(gso gsoVar, boolean z, Function1 function1, rk5 rk5Var, int i) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1182809824);
        int i2 = (wceVar.h(gsoVar) ? 32 : 16) | i | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        boolean z2 = false;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(gsoVar, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            if (gsoVar != null) {
                uhlVar.setValue(gsoVar);
            }
            if (z && gsoVar != null) {
                z2 = true;
            }
            Object objO1 = wceVar.o0();
            byte b = 6;
            if (objO1 == pk5Var) {
                objO1 = new z9(b);
                wceVar.R0(objO1);
            }
            ipa ipaVarA = bpa.p(1, (Function1) objO1).a(bpa.f(null, 3));
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new z9(b);
                wceVar.R0(objO2);
            }
            j740.g(z2, fk3.a.a(l7l.b, jy9.j), ipaVarA, bpa.t(1, (Function1) objO2).a(bpa.g(null, 3)), null, szr.K(161985800, wceVar, new v9b(uhlVar, function1)), wceVar, 200064, 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) gsoVar, z, (Object) function1, i, (byte) 20);
        }
    }

    public static final gyp c0(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a));
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            objO0 = new gyp(locale);
            wceVar.R0(objO0);
        }
        return (gyp) objO0;
    }

    public static final void d(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1449170328);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            function1 = function0;
            ss4.i.k(new bpy(R.string.park_download_education_alert_offline_title), new tb60(new bpy(R.string.park_download_education_alert_offline_confirm_button), function0), null, new bpy(R.string.park_download_education_alert_offline_description), d0f.g, function1, null, null, wceVar, 24576 | ((i2 << 15) & 458752), 196);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function1, i, (byte) 10);
        }
    }

    public static final pmr d0(xlr xlrVar, p410 p410Var) {
        xlrVar.getClass();
        p410Var.getClass();
        int i = xlrVar.d;
        if ((i & 8) == 8) {
            pmr pmrVar = xlrVar.h;
            pmrVar.getClass();
            return pmrVar;
        }
        if ((i & 16) == 16) {
            return p410Var.b(xlrVar.i);
        }
        k530.f("No returnType in ProtoBuf.Function");
        return null;
    }

    public static final void e(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(672266277);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new v3q((byte) 27);
                wceVar.R0(objO0);
            }
            rcg rcgVarE = zwk.e(str, (Function1) objO0, wceVar);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            p45.c(rcgVarE, null, phw.o(l7lVar, 220.0f, 220.0f).d(new e0g(jy9.p)), null, ofj.h, wceVar, 1572912, 3512);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7lVar, y29.E));
            tsi.B(6, 0, wceVar, phw.e(l7lVar, 1.0f));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 16);
        }
    }

    public static final pmr e0(emr emrVar, p410 p410Var) {
        emrVar.getClass();
        p410Var.getClass();
        int i = emrVar.d;
        if ((i & 8) == 8) {
            pmr pmrVar = emrVar.h;
            pmrVar.getClass();
            return pmrVar;
        }
        if ((i & 16) == 16) {
            return p410Var.b(emrVar.i);
        }
        k530.f("No returnType in ProtoBuf.Property");
        return null;
    }

    public static final void f(long j, crn crnVar, yun yunVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1253294313);
        int i2 = i | (wceVar2.g(j) ? 4 : 2) | (wceVar2.f(crnVar.ordinal()) ? 32 : 16) | (wceVar2.f(yunVar.ordinal()) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            pqg pqgVar = new pqg((Object) crnVar, (byte) 12);
            l7l l7lVar = l7l.b;
            o7l o7lVarP = e78.p(l7lVar, pqgVar);
            zfx.b.getClass();
            o7l o7lVarW = e78.w(ut3.G0(o7lVarP, y29.D, y29.C));
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarW);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            String string = ((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)).getResources().getString(R.string.percentage, Integer.valueOf((int) j));
            vlfVar.t(yjx.g(string, string), viy.Size100, l7lVar, false, null, null, null, yunVar.getColor(), null, null, 0, 1, null, 0, wceVar2, 432, 384, 28408);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new akn(j, crnVar, yunVar, i, (byte) 0);
        }
    }

    public static final void f0(TextInputEditText textInputEditText, boolean z) {
        textInputEditText.getClass();
        if (!z) {
            textInputEditText.setKeyListener(null);
            textInputEditText.setCursorVisible(false);
        } else {
            if (textInputEditText.getKeyListener() == null) {
                textInputEditText.setKeyListener(TextKeyListener.getInstance());
            }
            textInputEditText.setCursorVisible(true);
        }
    }

    public static final void g(String str, rk5 rk5Var, int i) {
        String str2;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(602707990);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            str2 = str;
            p45.c(str2, null, hzg.i(phw.n(l7l.b, 36.0f), pwt.b(16.0f)), null, ofj.g, wceVar, (i2 & 14) | 1572912, 4024);
        } else {
            str2 = str;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str2, i, (byte) 18);
        }
    }

    public static final void g0(TextInputLayout textInputLayout, String str) {
        textInputLayout.getClass();
        if (str == null || StringsKt.T(str)) {
            Object objJ = zlv.j(ghz.b(textInputLayout, new fmy((byte) 0)));
            TextInputEditText textInputEditText = objJ instanceof TextInputEditText ? (TextInputEditText) objJ : null;
            if (textInputEditText == null) {
                return;
            }
            textInputEditText.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            textInputLayout.setError(null);
            return;
        }
        Drawable drawable = textInputLayout.getContext().getDrawable(R.drawable.ic_error_icon);
        if (drawable == null) {
            return;
        }
        Object objJ2 = zlv.j(ghz.b(textInputLayout, new byx((byte) 29)));
        TextInputEditText textInputEditText2 = objJ2 instanceof TextInputEditText ? (TextInputEditText) objJ2 : null;
        if (textInputEditText2 == null) {
            return;
        }
        textInputEditText2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        textInputLayout.setError(str);
    }

    public static final void h(int i, String str, o7l o7lVar, rk5 rk5Var, int i2) {
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(43500622);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2 | (wceVar.h(str) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.w0();
        } else if (str == null) {
            wceVar.F0(-1152944868);
            wceVar.w(false);
        } else {
            wceVar.F0(-1152944867);
            if (str.length() > 0) {
                wceVar.F0(1797074374);
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                wceVar.F0(-1158838242);
                tf1 tf1Var = new tf1();
                vlf vlfVar = vlf.u;
                tf1Var.h(vlf.T(viy.Size200, wceVar));
                tf1Var.e(uq50.d0(wceVar, i));
                tf1Var.e(": ");
                tf1Var.h(vlf.T(uiy.Size200, wceVar));
                tf1Var.e(str);
                vf1 vf1VarI = tf1Var.i();
                wceVar.w(false);
                z = false;
                vlfVar.I(new toy(vf1VarI), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                z = false;
                wceVar.F0(1797639442);
                wceVar.w(false);
            }
            wceVar.w(z);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oet(i, str, o7lVar, i2);
        }
    }

    public static boolean h0(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    public static final void i(jxt jxtVar, lf7 lf7Var, rk5 rk5Var, int i) {
        lf7 lf7Var2;
        wce wceVar;
        int i2;
        bpy bpyVar;
        kq3 kq3Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1406243635);
        int i3 = (wceVar2.h(jxtVar) ? 4 : 2) | i | (wceVar2.h(lf7Var) ? 32 : 16);
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            boolean z = jxtVar instanceof dxt;
            pk5 pk5Var = qk5.a;
            if (z) {
                wceVar2.F0(293369042);
                jy9 jy9Var = jy9.r;
                boolean z2 = true;
                bpy bpyVar2 = new bpy(R.string.cancel);
                bpy bpyVar3 = new bpy(R.string.cancel);
                if ((i3 & SyslogConstants.LOG_ALERT) != 32) {
                    z2 = false;
                }
                Object objO0 = wceVar2.o0();
                if (z2 || objO0 == pk5Var) {
                    objO0 = new pbs(0, lf7Var, lf7.class, "onRouteAssistantBuildingCancelClick", "onRouteAssistantBuildingCancelClick()V", 0, (byte) 19);
                    wceVar2.R0(objO0);
                }
                jy9Var.B(bpyVar3, bpyVar2, (Function0) ((dfh) objO0), null, null, false, false, null, 0, 0, wceVar2, 0, 4088);
                wceVar2.w(false);
                lf7Var2 = lf7Var;
                wceVar = wceVar2;
            } else {
                boolean z3 = true;
                if (!(jxtVar instanceof fxt)) {
                    throw yjx.p(wceVar2, -1514559334, false);
                }
                wceVar2.F0(-1514548056);
                gjk gjkVar = gjk.d;
                bpy bpyVar4 = new bpy(R.string.retry);
                bpy bpyVar5 = new bpy(R.string.retry);
                int i4 = i3 & SyslogConstants.LOG_ALERT;
                boolean z4 = i4 == 32;
                Object objO1 = wceVar2.o0();
                if (z4 || objO1 == pk5Var) {
                    i2 = i4;
                    bpyVar = bpyVar5;
                    pbs pbsVar = new pbs(0, lf7Var, lf7.class, "onRouteAssistantBuildingRetryClick", "onRouteAssistantBuildingRetryClick()V", 0, (byte) 20);
                    wceVar2.R0(pbsVar);
                    objO1 = pbsVar;
                } else {
                    i2 = i4;
                    bpyVar = bpyVar5;
                }
                kq3 kq3Var2 = new kq3(bpyVar4, bpyVar, (Function0) ((dfh) objO1));
                bpy bpyVar6 = new bpy(R.string.cancel);
                bpy bpyVar7 = new bpy(R.string.cancel);
                if (i2 != 32) {
                    z3 = false;
                }
                Object objO2 = wceVar2.o0();
                if (z3 || objO2 == pk5Var) {
                    kq3Var = kq3Var2;
                    pbs pbsVar2 = new pbs(0, lf7Var, lf7.class, "onRouteAssistantBuildingCancelClick", "onRouteAssistantBuildingCancelClick()V", 0, (byte) 21);
                    lf7Var2 = lf7Var;
                    wceVar2.R0(pbsVar2);
                    objO2 = pbsVar2;
                } else {
                    lf7Var2 = lf7Var;
                    kq3Var = kq3Var2;
                }
                wceVar = wceVar2;
                gjkVar.G0(kq3Var, new kq3(bpyVar6, bpyVar7, (Function0) ((dfh) objO2)), null, nq3.Fill, wceVar, 24576);
                wceVar.w(false);
            }
        } else {
            lf7Var2 = lf7Var;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(jxtVar, lf7Var2, i, (byte) 11);
        }
    }

    public static void i0(xb4 xb4Var) {
        xb4Var.o(3);
        xb4Var.o(8);
        boolean zF = xb4Var.f();
        boolean zF2 = xb4Var.f();
        if (zF) {
            xb4Var.o(5);
        }
        if (zF2) {
            xb4Var.o(6);
        }
    }

    public static final void j(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        byte b;
        o7l o7lVar2;
        Object gmqVar;
        uhl uhlVar;
        pk5 pk5Var;
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(652053298);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            cpy bpyVar = new bpy(R.string.custom_routes_route_assistant_analyzing);
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                if (cpyVar != null) {
                    bpyVar = cpyVar;
                }
                objO0 = b.d(bpyVar, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var2) {
                objO1 = b.d(Boolean.TRUE, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar3 = (uhl) objO1;
            float f = ((Boolean) uhlVar3.getValue()).booleanValue() ? 1.0f : 0.0f;
            Continuation continuation = null;
            w5x w5xVarB = ub1.b(f, uq50.o0(200, 0, null, 6), "RouteAssistantBuildingCaptionAlpha", wceVar, 3120, 20);
            boolean z = (i3 & 14) == 4;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var2) {
                uhlVar = uhlVar2;
                pk5Var = pk5Var2;
                gmqVar = new gmq((Object) cpyVar, (Object) uhlVar, (Object) uhlVar3, continuation, (byte) 21);
                wceVar.R0(gmqVar);
            } else {
                pk5Var = pk5Var2;
                gmqVar = objO2;
                uhlVar = uhlVar2;
            }
            isg.k(wceVar, cpyVar, (Function2) gmqVar);
            boolean zH = wceVar.h(w5xVarB);
            Object objO3 = wceVar.o0();
            if (zH || objO3 == pk5Var) {
                objO3 = new u03(w5xVarB, (byte) 16);
                wceVar.R0(objO3);
            }
            o7lVar2 = l7l.b;
            o7l o7lVarZ = ln1.Z(o7lVar2, (Function1) objO3);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarZ);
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
            b = 1;
            vlf.u.y((cpy) uhlVar.getValue(), null, new uhy(3), null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bxt(cpyVar, o7lVar2, i, b);
        }
    }

    public static void j0(xb4 xb4Var) {
        int iG;
        int iG2 = xb4Var.g(2);
        if (iG2 == 0) {
            xb4Var.o(6);
            return;
        }
        int iZ = Z(xb4Var, 5, 8, 16) + 1;
        if (iG2 == 1) {
            xb4Var.o(iZ * 7);
            return;
        }
        if (iG2 == 2) {
            boolean zF = xb4Var.f();
            int i = zF ? 1 : 5;
            int i2 = zF ? 7 : 5;
            int i3 = zF ? 8 : 6;
            int i4 = 0;
            while (i4 < iZ) {
                if (xb4Var.f()) {
                    xb4Var.o(7);
                    iG = 0;
                } else {
                    if (xb4Var.g(2) == 3 && xb4Var.g(i2) * i != 0) {
                        xb4Var.n();
                    }
                    iG = xb4Var.g(i3) * i;
                    if (iG != 0 && iG != 180) {
                        xb4Var.n();
                    }
                    xb4Var.n();
                }
                if (iG != 0 && iG != 180 && xb4Var.f()) {
                    i4++;
                }
                i4++;
            }
        }
    }

    public static final void k(jxt jxtVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(734497164);
        int i2 = (wceVar.h(jxtVar) ? 4 : 2) | i;
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else if (jxtVar instanceof dxt) {
            wceVar.F0(1477143970);
            l(((dxt) jxtVar).a, o7lVar, wceVar, 48);
            wceVar.w(false);
        } else {
            if (!(jxtVar instanceof fxt)) {
                throw yjx.p(wceVar, 1477142104, false);
            }
            wceVar.F0(1477149600);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            l29 l29Var = l29.d;
            n(((fxt) jxtVar).b, 27648, wceVar, o7lVar);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(jxtVar, o7lVar, i, (byte) 10);
        }
    }

    public static final List k0(flr flrVar, p410 p410Var) {
        flrVar.getClass();
        p410Var.getClass();
        List arrayList = flrVar.i;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List list = flrVar.j;
            list.getClass();
            List<Integer> list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(p410Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    public static final void l(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1098128088);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            o(null, wceVar, 0);
            j(cpyVar, null, wceVar, i2 & 14);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bxt(cpyVar, o7lVar, i, b);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final cn l0(ggz ggzVar) {
        String uid = ggzVar.getUid();
        if (uid == null) {
            return null;
        }
        switch (uid.hashCode()) {
            case -1669823330:
                if (uid.equals("bike-touring")) {
                    return cn.BikeTouring;
                }
                return null;
            case -1217273832:
                if (uid.equals("hiking")) {
                    return cn.Hiking;
                }
                return null;
            case -180325461:
                if (uid.equals("road-biking")) {
                    return cn.RoadBiking;
                }
                return null;
            case -171797602:
                if (uid.equals("mountain-biking")) {
                    return cn.MountainBiking;
                }
                return null;
            case 551177314:
                if (uid.equals("backpacking")) {
                    return cn.Backpacking;
                }
                return null;
            case 1118815609:
                if (uid.equals("walking")) {
                    return cn.Walking;
                }
                return null;
            case 1227130104:
                if (uid.equals("trail-running")) {
                    return cn.TrailRunning;
                }
                return null;
            default:
                return null;
        }
    }

    public static final void m(jxt jxtVar, lf7 lf7Var, o7l o7lVar, Function1 function1, rk5 rk5Var, int i) {
        o7l o7lVar2;
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1297305360);
        int i2 = i | (wceVar.h(jxtVar) ? 4 : 2) | (wceVar.h(lf7Var) ? 32 : 16) | 384 | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            w2l.k.N0(szr.K(1478426284, wceVar, new xun(jxtVar, lf7Var)), null, function1, 0L, wceVar, ((i2 >> 3) & 896) | 24582);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) jxtVar, (Object) lf7Var, (Object) o7lVar2, (Object) function1, i, (byte) 9);
        }
    }

    public static final pmr m0(nmr nmrVar, p410 p410Var) {
        p410Var.getClass();
        int i = nmrVar.c;
        if ((i & 2) == 2) {
            return nmrVar.e;
        }
        if ((i & 4) == 4) {
            return p410Var.b(nmrVar.f);
        }
        return null;
    }

    public static final void n(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        int i4 = i;
        bx8 bx8Var = bx8.I;
        l29 l29Var = l29.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-814146531);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(bx8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(l29Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(i4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(null) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            ia3 ia3Var = jy9.p;
            x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            int i5 = i3;
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.Large;
            l7l l7lVar = l7l.b;
            ofjVar.h(bx8Var, null, phw.n(l7lVar, 32.0f), m8gVar, l29Var, wceVar, (i5 & 14) | 3504 | ((i5 << 9) & 57344), 0);
            x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            i4 = i;
            vlf.u.y(new bpy(i4), null, new uhy(3), null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            wceVar = wceVar;
            wceVar.F0(-1070367972);
            wceVar.w(false);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a1e(i4, i2, o7lVar);
        }
    }

    public static final pmr n0(xmr xmrVar, p410 p410Var) {
        xmrVar.getClass();
        p410Var.getClass();
        int i = xmrVar.d;
        if ((i & 4) == 4) {
            pmr pmrVar = xmrVar.g;
            pmrVar.getClass();
            return pmrVar;
        }
        if ((i & 8) == 8) {
            return p410Var.b(xmrVar.h);
        }
        k530.f("No type in ProtoBuf.ValueParameter");
        return null;
    }

    public static final void o(o7l o7lVar, rk5 rk5Var, int i) {
        byte b;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1494901856);
        int i2 = i | 6;
        byte b2 = 2;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            wceVar.A0(-2081604244, Boolean.valueOf(szr.D(wceVar)));
            elj eljVarV = shj.V(R.raw.route_loading, wceVar, 0);
            rkj rkjVarM = a930.m(eljVarV, false, null, Integer.MAX_VALUE, wceVar, 958);
            yh6 yh6Var = ofj.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarT = phw.t(phw.g(l7lVar, 120.0f), 0.0f, 264.0f, 1);
            boolean zH = wceVar.h(rkjVarM);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new haf(rkjVarM, b2);
                wceVar.R0(objO0);
            }
            b = 0;
            e78.c(eljVarV, (Function0) objO0, o7lVarT, false, false, false, false, null, false, null, null, yh6Var, false, false, null, null, false, wceVar, 0, 48, 129016);
            wceVar = wceVar;
            wceVar.w(false);
            o7lVar2 = l7lVar;
        } else {
            b = 0;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar2, i, b);
        }
    }

    public static final pmr o0(rmr rmrVar, p410 p410Var) {
        p410Var.getClass();
        int i = rmrVar.d;
        if ((i & 4) == 4) {
            pmr pmrVar = rmrVar.h;
            pmrVar.getClass();
            return pmrVar;
        }
        if ((i & 8) == 8) {
            return p410Var.b(rmrVar.i);
        }
        k530.f("No underlyingType in ProtoBuf.TypeAlias");
        return null;
    }

    public static final void p(w9v w9vVar, Function1 function1, gh5 gh5Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        gh5 gh5Var2;
        o7l o7lVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(474257903);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(w9vVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            gh5Var2 = gh5Var;
            i2 |= wceVar.j(gh5Var2) ? 256 : 128;
        } else {
            gh5Var2 = gh5Var;
        }
        int i3 = i2 | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 2.0f, 7);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            String str = w9vVar.b().a;
            yh6 yh6Var = ofj.g;
            o7l o7lVarB = phw.b(phw.e(l7lVar, 1.0f), 0.0f, 300.0f, 1);
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new g9v(function1, w9vVar, (byte) 0);
                wceVar.R0(objO1);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarB, false, null, null, (Function0) objO1, 15);
            gh5 gh5Var3 = psg.f;
            gh5 gh5Var4 = psg.g;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new hip(uhlVar, (byte) 27);
                wceVar.R0(objO2);
            }
            thj.s(str, null, o7lVarC, gh5Var3, null, gh5Var4, null, (Function1) objO2, null, yh6Var, wceVar, 102260784, 48, 128680);
            wceVar = wceVar;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            ka3 ka3Var = jy9.i;
            fk3 fk3Var = fk3.a;
            j740.g(zBooleanValue, fk3Var.a(l7lVar, ka3Var), bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-1320548275, wceVar, new o1r(HttpConstants.CR)), wceVar, 200064, 16);
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.getClass();
            int i4 = i3 << 3;
            gh5Var2.invoke(fk3Var, w9vVar, bool, wceVar, Integer.valueOf((i4 & 7168) | (i4 & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) w9vVar, (Object) function1, (Object) gh5Var, (Object) o7lVar2, i, (byte) 5);
        }
    }

    public static final List p0(umr umrVar, p410 p410Var) {
        umrVar.getClass();
        p410Var.getClass();
        List arrayList = umrVar.i;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            List list = umrVar.j;
            list.getClass();
            List<Integer> list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(p410Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    public static final void q(final hd30 hd30Var, final mxt mxtVar, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        mxtVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-331770478);
        int i2 = (wceVar.j(hd30Var) ? 4 : 2) | i | (wceVar.j(mxtVar) ? 32 : 16);
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objN = wceVar.n(s3j.a);
            boolean z = objN instanceof mk1;
            Continuation continuation = null;
            mk1 mk1Var = z ? (mk1) objN : null;
            if (mk1Var == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(hd30Var, mxtVar, i, b) { // from class: i3w
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ hd30 c;
                        public final /* synthetic */ mxt d;

                        {
                            this.b = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.b;
                            mxt mxtVar2 = this.d;
                            hd30 hd30Var2 = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    c8j.q(hd30Var2, mxtVar2, rk5Var2, p45.i0(73));
                                    break;
                                default:
                                    c8j.q(hd30Var2, mxtVar2, rk5Var2, p45.i0(73));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                e1s e1sVar = hd30Var.g;
                boolean zJ = ((i2 & 14) == 4 || wceVar.j(hd30Var)) | ((i2 & SyslogConstants.LOG_ALERT) == 32 || wceVar.j(mxtVar)) | wceVar.j(mk1Var);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    zx5 zx5Var = new zx5((Object) mxtVar, (Object) mk1Var, (Object) hd30Var, continuation, (byte) 27);
                    wceVar.R0(zx5Var);
                    objO0 = zx5Var;
                }
                v5g.j(e1sVar, (Function2) objO0, wceVar, 0);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(hd30Var, mxtVar, i, b2) { // from class: i3w
                public final /* synthetic */ byte b;
                public final /* synthetic */ hd30 c;
                public final /* synthetic */ mxt d;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    mxt mxtVar2 = this.d;
                    hd30 hd30Var2 = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            c8j.q(hd30Var2, mxtVar2, rk5Var2, p45.i0(73));
                            break;
                        default:
                            c8j.q(hd30Var2, mxtVar2, rk5Var2, p45.i0(73));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final pmr q0(xmr xmrVar, p410 p410Var) {
        xmrVar.getClass();
        p410Var.getClass();
        int i = xmrVar.d;
        if ((i & 16) == 16) {
            return xmrVar.i;
        }
        if ((i & 32) == 32) {
            return p410Var.b(xmrVar.j);
        }
        return null;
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
    public static final void r(int i, rk5 rk5Var, tfg tfgVar, o7l o7lVar, Function0 function0, Function0 function1, Function1 function2) {
        o7l o7lVar2;
        jy9 jy9Var = jy9.r;
        function2.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(642356105);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.G, false, new pt3((byte) 25));
            ia3 ia3Var = jy9.p;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            l7l l7lVar2 = l7lVar;
            vlf.u.J(new apy("Story grid"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            wceVar.F0(1721350767);
            int i3 = 0;
            for (Object obj : tfgVar.b) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                de30 de30Var = (de30) obj;
                cpy apyVar = new apy(fbu.f(i4, "Share slide "));
                o7l o7lVarE = phw.e(l7lVar2, 1.0f);
                boolean zH = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(de30Var);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new jbx(function2, de30Var);
                    wceVar.R0(objO0);
                }
                jy9Var.E(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                i3 = i4;
                l7lVar2 = l7lVar2;
            }
            l7l l7lVar3 = l7lVar2;
            wceVar.w(false);
            jy9Var.E(new apy("Card stack click"), null, function0, phw.e(l7lVar3, 1.0f), null, false, false, null, null, 0, 0, wceVar, (i2 & 896) | 48, 4080);
            jy9Var.E(new apy("Close"), null, function1, phw.e(l7lVar3, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 >> 3) & 896) | 48, 4080);
            wceVar.w(true);
            o7lVar2 = l7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(tfgVar, function2, function0, function1, o7lVar2, i, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final od10 r0(od10 od10Var, vmh vmhVar) {
        od10Var.getClass();
        if (od10Var instanceof w410) {
            return r0(((w410) od10Var).getOrigin(), vmhVar);
        }
        if (vmhVar == null || vmhVar.equals(od10Var)) {
            return od10Var;
        }
        if (od10Var instanceof vcw) {
            return new zcw((vcw) od10Var, vmhVar);
        }
        if (od10Var instanceof zad) {
            return new dbd((zad) od10Var, vmhVar);
        }
        k530.a();
        return null;
    }

    public static final void s(qtn qtnVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        qtnVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2081875229);
        int i3 = i | (wceVar.j(qtnVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            zfx.b.getClass();
            float f = y29.D;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            String strD0 = uq50.d0(wceVar, R.string.observation_select_result_click_action);
            boolean z2 = (i3 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 7);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVar, false, strD0, null, (Function0) objO0, 13);
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, f, 0.0f, 0.0f, 13);
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(al6.h, ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            j42 j42Var2 = new j42(y29.C, true, new b31((byte) 25));
            uvh uvhVar = new uvh(1.0f, false);
            idu iduVarA2 = hdu.a(j42Var2, ja3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVar);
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
            vun vunVar = qtnVar.g;
            String str = vunVar != null ? vunVar.a : null;
            if (str == null) {
                wceVar.F0(-705978785);
                i2 = 0;
                wceVar.w(false);
            } else {
                i2 = 0;
                wceVar.F0(-705978784);
                a(str, wceVar, 0);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, i2);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            vlf vlfVar = vlf.u;
            float f2 = y29.A;
            o7l o7lVarJ1 = ut3.J0(l7lVar, f2, 0.0f, 0.0f, 0.0f, 14);
            apy apyVarF = dpy.f(qtnVar.e);
            viy viyVar = viy.Size200;
            l29 l29Var = l29.d;
            float f3 = qbi.b;
            vlfVar.t(apyVarF, viyVar, o7lVarJ1, false, null, new tbi(0, f3, 0), null, l29Var, null, null, 0, 0, null, 0, wceVar, 48, 0, 32472);
            wceVar = wceVar;
            String str2 = qtnVar.f;
            if (str2 == null) {
                wceVar.F0(1324096256);
                wceVar.w(false);
            } else {
                wceVar.F0(1324096257);
                vlfVar.t(new apy(str2), uiy.Size100, ut3.J0(l7lVar, f2, 0.0f, 0.0f, 0.0f, 14), false, null, new tbi(0, f3, 0), null, o29.d, null, null, 0, 0, null, 0, wceVar, 48, 0, 32472);
                wceVar = wceVar;
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
            f(qtnVar.b, qtnVar.c, qtnVar.d, wceVar, 0);
            wceVar.w(true);
            if (z) {
                wceVar.F0(1804446107);
                wceVar.w(false);
            } else {
                wceVar.F0(1804392291);
                jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) qtnVar, z, (Object) function0, (Object) o7lVar, i, (byte) 20);
        }
    }

    public static void s0(ix30 ix30Var, v42 v42Var) {
        for (int i = 0; i < ix30Var.b(); i++) {
            long jW = ix30Var.w(i);
            ArrayList arrayListE = ix30Var.e(jW);
            if (!arrayListE.isEmpty()) {
                if (i == ix30Var.b() - 1) {
                    ea20.q();
                    return;
                } else {
                    long jW2 = ix30Var.w(i + 1) - ix30Var.w(i);
                    if (jW2 > 0) {
                        v42Var.mo566a(new cx30(jW, jW2, arrayListE));
                    }
                }
            }
        }
    }

    public static final void t(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1199054183);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            zfx.b.getClass();
            float f = y29.l;
            float f2 = y29.K;
            l7l l7lVar = l7l.b;
            jy9Var.F(phw.n(l7lVar, f2), f, false, wceVar, 0, 4);
            e78.d(wceVar, phw.r(l7lVar, y29.D));
            uvh uvhVar = new uvh(1.0f, true);
            ia3 ia3Var = jy9.o;
            float f3 = y29.C;
            x05 x05VarA = v05.a(new j42(f3, true, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            u(0.85f, wceVar, 6);
            u(0.65f, wceVar, 6);
            wceVar.w(true);
            e78.d(wceVar, phw.r(l7lVar, f3));
            jy9Var.F(phw.n(l7lVar, y29.G), y29.m, false, wceVar, 0, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 18);
        }
    }

    public static final void u(float f, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-710944988);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            o7l o7lVarE = phw.e(l7l.b, f);
            zfx.b.getClass();
            jy9Var.G(0, wceVar, phw.g(o7lVarE, y29.E), false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pf9(f, i, (byte) 4);
        }
    }

    public static final void v(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-13301507);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-1876498873);
            for (int i3 = 0; i3 < 2; i3++) {
                bx9 bx9Var = biw.a;
                jy9.G.F(phw.o(l7lVar, 80.0f, y29.t), y29.o, false, wceVar, 0, 4);
            }
            wceVar.w(false);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 17);
        }
    }

    public static final void w(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-965247214);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            o7l o7lVarE = phw.e(l7l.b, 0.7f);
            zfx.b.getClass();
            jy9Var.G(0, wceVar, phw.g(o7lVarE, y29.H), false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ih10(i, (byte) 5);
        }
    }

    public static final void x(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1399637603);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            zfx.b.getClass();
            float f = y29.K + y29.I;
            float f2 = y29.H;
            l7l l7lVar = l7l.b;
            jy9Var.G(0, wceVar, phw.o(l7lVar, f, f2), false);
            jy9Var.G(0, wceVar, phw.o(l7lVar, y29.J, y29.E), false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ih10(i, (byte) 6);
        }
    }

    public static final void y(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1763284972);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            bx9 bx9Var = AndroidCompositionLocals_androidKt.a;
            Configuration configuration = (Configuration) wceVar.n(bx9Var);
            bx9 bx9Var2 = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) wceVar.n(bx9Var2);
            boolean zH = wceVar.h(configuration) | wceVar.h(context);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                Configuration configuration2 = new Configuration(configuration);
                configuration2.setLocale(new Locale("en", "US"));
                objO0 = new Pair(configuration2, context.createConfigurationContext(configuration2));
                wceVar.R0(objO0);
            }
            Pair pair = (Pair) objO0;
            Configuration configuration3 = (Configuration) pair.b;
            Context context2 = (Context) pair.c;
            cor corVarA = bx9Var.a(configuration3);
            context2.getClass();
            isg.c(new cor[]{corVarA, bx9Var2.a(context2)}, szr.K(-9438036, wceVar, new zom(gh5Var, (byte) 12)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zom(gh5Var, i, HttpConstants.CR);
        }
    }

    public static final pmr z(pmr pmrVar, p410 p410Var) {
        pmrVar.getClass();
        p410Var.getClass();
        int i = pmrVar.d;
        if ((i & 1024) == 1024) {
            return pmrVar.p;
        }
        if ((i & 2048) == 2048) {
            return p410Var.b(pmrVar.q);
        }
        return null;
    }
}
