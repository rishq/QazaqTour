package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditFragment;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r2j {
    /* JADX WARN: Code duplicated, block: B:41:0x0087 A[RETURN] */
    public static final boolean A(gnd gndVar, cc1 cc1Var) {
        and andVarH1 = gndVar.h1();
        int[] iArr = h8o.a;
        int i = iArr[andVarH1.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                return O(gndVar, cc1Var);
            }
            if (i != 4) {
                k530.a();
                return false;
            }
            if (!O(gndVar, cc1Var)) {
                if (!(gndVar.e1().a ? ((Boolean) cc1Var.invoke(gndVar)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        gnd gndVarD = yg8.D(gndVar);
        if (gndVarD == null) {
            k530.f("ActiveParent must have a focusedChild");
            return false;
        }
        int i2 = iArr[gndVarD.h1().ordinal()];
        if (i2 == 1) {
            if (A(gndVarD, cc1Var) || E(gndVar, gndVarD, 2, cc1Var) || (gndVarD.e1().a && ((Boolean) cc1Var.invoke(gndVarD)).booleanValue())) {
                return true;
            }
            return false;
        }
        if (i2 == 2 || i2 == 3) {
            return E(gndVar, gndVarD, 2, cc1Var);
        }
        if (i2 != 4) {
            k530.a();
            return false;
        }
        k530.f("ActiveParent must have a focusedChild");
        return false;
    }

    public static final float B(long j, float f, long j2, long j3) {
        long jU = uq50.u(vz4.c(j, f), j3);
        float fR = uq50.R(uq50.u(j2, jU)) + 0.05f;
        float fR2 = uq50.R(jU) + 0.05f;
        return Math.max(fR, fR2) / Math.min(fR, fR2);
    }

    public static final boolean C(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static final boolean D(gnd gndVar, cc1 cc1Var) {
        int i = h8o.a[gndVar.h1().ordinal()];
        if (i == 1) {
            gnd gndVarD = yg8.D(gndVar);
            if (gndVarD != null) {
                return D(gndVarD, cc1Var) || E(gndVar, gndVarD, 1, cc1Var);
            }
            k530.f("ActiveParent must have a focusedChild");
            return false;
        }
        if (i == 2 || i == 3) {
            return P(gndVar, cc1Var);
        }
        if (i == 4) {
            return gndVar.e1().a ? ((Boolean) cc1Var.invoke(gndVar)).booleanValue() : P(gndVar, cc1Var);
        }
        k530.a();
        return false;
    }

    public static final boolean E(gnd gndVar, gnd gndVar2, int i, cc1 cc1Var) {
        if (Q(gndVar, gndVar2, i, cc1Var)) {
            return true;
        }
        Boolean bool = (Boolean) keh.o0(gndVar, i, new i8o(((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).g(), gndVar, gndVar2, i, cc1Var));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final dgn F(rj00 rj00Var) {
        yel yelVar = rj00Var.a;
        ArrayList arrayList = new ArrayList();
        for (wtq wtqVar : yelVar.b) {
            ArrayList arrayList2 = new ArrayList(jz4.q(10, wtqVar));
            for (oig oigVar : wtqVar.b) {
                int i = oigVar.a;
                f8j f8jVar = oigVar.b;
                arrayList2.add(new pig(f8jVar.a(), f8jVar.d(), f8jVar.f(), i));
            }
            oz4.w(arrayList, arrayList2);
        }
        if (arrayList.size() < 2 || arrayList.size() < 2 || arrayList.size() > 100000) {
            return null;
        }
        return new dgn(arrayList);
    }

    public static final jw7 G(vmh vmhVar) {
        zmh zmhVarG0 = vmhVar.g0();
        jw7 jw7Var = zmhVarG0 instanceof jw7 ? (jw7) zmhVarG0 : null;
        if (jw7Var == null || !jw7Var.L()) {
            return null;
        }
        return jw7Var;
    }

    public static final int H(v7f v7fVar) {
        v7fVar.getClass();
        vei veiVarB = a.b();
        ArrayList arrayList = v7fVar.b;
        int size = arrayList.size();
        int iR = 0;
        for (int i = 0; i < size; i++) {
            t7f t7fVar = (t7f) arrayList.get(i);
            t7fVar.getClass();
            veiVarB.add(t7fVar);
        }
        vei veiVarA = a.a(veiVarB);
        veiVarA.getClass();
        ListIterator listIterator = veiVarA.listIterator(0);
        while (true) {
            uei ueiVar = (uei) listIterator;
            if (!ueiVar.hasNext()) {
                return iR;
            }
            iR += q2j.R((t7f) ueiVar.next());
        }
    }

    public static int I(float f) {
        return Float.hashCode(f);
    }

    public static apy J(int i, boolean z) {
        String str = LocalTime.of(i, 0).format((z ? km00.d : km00.c).withLocale(Locale.getDefault()));
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return new apy(lowerCase);
    }

    public static final boolean K(vmh vmhVar) {
        zmh zmhVarG0 = vmhVar.g0();
        jw7 jw7Var = zmhVarG0 instanceof jw7 ? (jw7) zmhVarG0 : null;
        if (jw7Var != null) {
            return jw7Var.L();
        }
        return false;
    }

    public static final void L(qd9 qd9Var, Function1 function1) {
        l8i l8iVarG = qd9Var.g();
        ln1.f0(szr.x(l8iVarG), null, null, new n0j(l8iVarG, qd9Var, function1, null, (byte) 3), 3);
    }

    public static RecordingEditFragment M() {
        return new RecordingEditFragment();
    }

    public static final boolean N(gnd gndVar, int i, cc1 cc1Var) {
        if (i == 1) {
            return D(gndVar, cc1Var);
        }
        if (i == 2) {
            return A(gndVar, cc1Var);
        }
        k530.f("This function should only be used for 1-D focus search");
        return false;
    }

    public static final boolean O(gnd gndVar, cc1 cc1Var) {
        Object[] objArr = new gnd[16];
        if (!gndVar.b.o) {
            gmg.b("visitChildren called on an unattached node");
        }
        cil cilVar = new cil(new n7l[16]);
        n7l n7lVar = gndVar.b;
        n7l n7lVar2 = n7lVar.g;
        if (n7lVar2 == null) {
            ln1.g(cilVar, n7lVar);
        } else {
            cilVar.c(n7lVar2);
        }
        int i = 0;
        while (true) {
            int i2 = cilVar.d;
            if (i2 == 0) {
                break;
            }
            n7l n7lVarT0 = (n7l) cilVar.n(i2 - 1);
            if ((n7lVarT0.e & 1024) == 0) {
                ln1.g(cilVar, n7lVarT0);
            } else {
                while (n7lVarT0 != null) {
                    if ((n7lVarT0.d & 1024) != 0) {
                        cil cilVar2 = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof gnd) {
                                gnd gndVar2 = (gnd) n7lVarT0;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = gndVar2;
                                i = i3;
                            } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                int i4 = 0;
                                for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                    if ((n7lVar3.d & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            n7lVarT0 = n7lVar3;
                                        } else {
                                            if (cilVar2 == null) {
                                                cilVar2 = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar2.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar2.c(n7lVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar2);
                        }
                        break;
                    }
                    n7lVarT0 = n7lVarT0.g;
                }
            }
        }
        Arrays.sort(objArr, 0, i, gp6.d);
        int i5 = i - 1;
        if (i5 < objArr.length) {
            while (i5 >= 0) {
                gnd gndVar3 = (gnd) objArr[i5];
                if (yg8.K(gndVar3) && A(gndVar3, cc1Var)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    public static final boolean P(gnd gndVar, cc1 cc1Var) {
        Object[] objArr = new gnd[16];
        if (!gndVar.b.o) {
            gmg.b("visitChildren called on an unattached node");
        }
        cil cilVar = new cil(new n7l[16]);
        n7l n7lVar = gndVar.b;
        n7l n7lVar2 = n7lVar.g;
        if (n7lVar2 == null) {
            ln1.g(cilVar, n7lVar);
        } else {
            cilVar.c(n7lVar2);
        }
        int i = 0;
        while (true) {
            int i2 = cilVar.d;
            if (i2 == 0) {
                break;
            }
            n7l n7lVarT0 = (n7l) cilVar.n(i2 - 1);
            if ((n7lVarT0.e & 1024) == 0) {
                ln1.g(cilVar, n7lVarT0);
            } else {
                while (n7lVarT0 != null) {
                    if ((n7lVarT0.d & 1024) != 0) {
                        cil cilVar2 = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof gnd) {
                                gnd gndVar2 = (gnd) n7lVarT0;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = gndVar2;
                                i = i3;
                            } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                int i4 = 0;
                                for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                    if ((n7lVar3.d & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            n7lVarT0 = n7lVar3;
                                        } else {
                                            if (cilVar2 == null) {
                                                cilVar2 = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar2.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar2.c(n7lVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar2);
                        }
                        break;
                    }
                    n7lVarT0 = n7lVarT0.g;
                }
            }
        }
        Arrays.sort(objArr, 0, i, gp6.d);
        for (int i5 = 0; i5 < i; i5++) {
            gnd gndVar3 = (gnd) objArr[i5];
            if (yg8.K(gndVar3) && D(gndVar3, cc1Var)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014c  */
    /* JADX WARN: Code duplicated, block: B:129:0x019e  */
    /* JADX WARN: Code duplicated, block: B:158:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[ADDED_TO_REGION, LOOP:6: B:92:0x013a->B:120:0x0187, LOOP_START, PHI: r13
  0x013a: PHI (r13v13 n7l) = (r13v7 n7l), (r13v14 n7l) binds: [B:91:0x0138, B:120:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0146  */
    public static final boolean Q(gnd gndVar, gnd gndVar2, int i, cc1 cc1Var) {
        n7l n7lVar;
        n7l n7lVar2;
        bvh bvhVarY0;
        xs2 xs2Var;
        n7l n7lVarT0;
        cil cilVar;
        if (gndVar.h1() != and.ActiveParent) {
            k530.f("This function should only be used within a parent that has focus.");
            return false;
        }
        Object[] objArr = new gnd[16];
        if (!gndVar.b.o) {
            gmg.b("visitChildren called on an unattached node");
        }
        cil cilVar2 = new cil(new n7l[16]);
        n7l n7lVar3 = gndVar.b;
        n7l n7lVar4 = n7lVar3.g;
        if (n7lVar4 == null) {
            ln1.g(cilVar2, n7lVar3);
        } else {
            cilVar2.c(n7lVar4);
        }
        int i2 = 0;
        while (true) {
            int i3 = cilVar2.d;
            n7lVar = null;
            if (i3 == 0) {
                break;
            }
            n7l n7lVarT1 = (n7l) cilVar2.n(i3 - 1);
            if ((n7lVarT1.e & 1024) == 0) {
                ln1.g(cilVar2, n7lVarT1);
            } else {
                while (n7lVarT1 != null) {
                    if ((n7lVarT1.d & 1024) != 0) {
                        cil cilVar3 = null;
                        while (n7lVarT1 != null) {
                            if (n7lVarT1 instanceof gnd) {
                                gnd gndVar3 = (gnd) n7lVarT1;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = gndVar3;
                                i2 = i4;
                            } else if ((n7lVarT1.d & 1024) != 0 && (n7lVarT1 instanceof du8)) {
                                int i5 = 0;
                                for (n7l n7lVar5 = ((du8) n7lVarT1).q; n7lVar5 != null; n7lVar5 = n7lVar5.g) {
                                    if ((n7lVar5.d & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            n7lVarT1 = n7lVar5;
                                        } else {
                                            if (cilVar3 == null) {
                                                cilVar3 = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT1 != null) {
                                                cilVar3.c(n7lVarT1);
                                                n7lVarT1 = null;
                                            }
                                            cilVar3.c(n7lVar5);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            n7lVarT1 = ln1.t0(cilVar3);
                        }
                        break;
                    }
                    n7lVarT1 = n7lVarT1.g;
                }
            }
        }
        Arrays.sort(objArr, 0, i2, gp6.d);
        if (i != 1) {
            if (i != 2) {
                k530.f("This function should only be used for 1-D focus search");
                return false;
            }
            IntRange intRangeL = ixr.l(0, i2);
            int i6 = intRangeL.b;
            int i7 = intRangeL.c;
            if (i6 <= i7) {
                boolean z = false;
                while (true) {
                    if (z) {
                        gnd gndVar4 = (gnd) objArr[i7];
                        if (yg8.K(gndVar4) && A(gndVar4, cc1Var)) {
                            return true;
                        }
                    }
                    if (Intrinsics.f(objArr[i7], gndVar2)) {
                        z = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7--;
                }
            }
            if (i != 1) {
                if (!gndVar.b.o) {
                    gmg.b("visitAncestors called on an unattached node");
                }
                n7lVar2 = gndVar.b.f;
                bvhVarY0 = ln1.y0(gndVar);
                loop5: while (bvhVarY0 != null) {
                    if ((((n7l) bvhVarY0.G.g).e & 1024) != 0) {
                        while (n7lVar2 != null) {
                            if ((n7lVar2.d & 1024) != 0) {
                                n7lVarT0 = n7lVar2;
                                cilVar = null;
                                while (n7lVarT0 != null) {
                                    if (n7lVarT0 instanceof gnd) {
                                        n7lVar = n7lVarT0;
                                        break loop5;
                                    }
                                    if ((n7lVarT0.d & 1024) == 0) {
                                    }
                                    n7lVarT0 = ln1.t0(cilVar);
                                }
                            }
                            n7lVar2 = n7lVar2.f;
                        }
                    }
                    bvhVarY0 = bvhVarY0.w();
                    if (bvhVarY0 != null) {
                    }
                }
                if (n7lVar != null) {
                    return ((Boolean) cc1Var.invoke(gndVar)).booleanValue();
                }
            }
            return false;
        }
        IntRange intRangeL2 = ixr.l(0, i2);
        int i8 = intRangeL2.b;
        int i9 = intRangeL2.c;
        if (i8 <= i9) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    gnd gndVar5 = (gnd) objArr[i8];
                    if (yg8.K(gndVar5) && D(gndVar5, cc1Var)) {
                        return true;
                    }
                }
                if (Intrinsics.f(objArr[i8], gndVar2)) {
                    z2 = true;
                }
                if (i8 == i9) {
                    break;
                }
                i8++;
            }
        }
        if (i != 1 && gndVar.e1().a) {
            if (!gndVar.b.o) {
                gmg.b("visitAncestors called on an unattached node");
            }
            n7lVar2 = gndVar.b.f;
            bvhVarY0 = ln1.y0(gndVar);
            loop5: while (bvhVarY0 != null) {
                if ((((n7l) bvhVarY0.G.g).e & 1024) != 0) {
                    while (n7lVar2 != null) {
                        if ((n7lVar2.d & 1024) != 0) {
                            n7lVarT0 = n7lVar2;
                            cilVar = null;
                            while (n7lVarT0 != null) {
                                if (n7lVarT0 instanceof gnd) {
                                    n7lVar = n7lVarT0;
                                    break loop5;
                                }
                                if ((n7lVarT0.d & 1024) == 0 && (n7lVarT0 instanceof du8)) {
                                    int i10 = 0;
                                    for (n7l n7lVar6 = ((du8) n7lVarT0).q; n7lVar6 != null; n7lVar6 = n7lVar6.g) {
                                        if ((n7lVar6.d & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                n7lVarT0 = n7lVar6;
                                            } else {
                                                if (cilVar == null) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (n7lVarT0 != null) {
                                                    cilVar.c(n7lVarT0);
                                                    n7lVarT0 = null;
                                                }
                                                cilVar.c(n7lVar6);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                n7lVarT0 = ln1.t0(cilVar);
                            }
                        }
                        n7lVar2 = n7lVar2.f;
                    }
                }
                bvhVarY0 = bvhVarY0.w();
                n7lVar2 = (bvhVarY0 != null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
            }
            if (n7lVar != null) {
                return ((Boolean) cc1Var.invoke(gndVar)).booleanValue();
            }
        }
        return false;
    }

    public static final void R(View view, boolean z) {
        Context context = view.getContext();
        context.getClass();
        int i = R.attr.denaliColorBackgroundTertiary;
        int iY = j740.y(z ? R.attr.denaliColorBackgroundPrimary : R.attr.denaliColorBackgroundTertiary, context);
        Context context2 = view.getContext();
        context2.getClass();
        if (!z) {
            i = R.attr.denaliColorBackgroundPrimary;
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new ColorDrawable[]{new ColorDrawable(iY), new ColorDrawable(j740.y(i, context2))});
        view.setBackground(transitionDrawable);
        transitionDrawable.setCrossFadeEnabled(true);
        transitionDrawable.startTransition(view.getContext().getResources().getInteger(R.integer.notification_focus_fade_animation_duration_millis));
    }

    public static final v6e S(w6e w6eVar) {
        if (w6eVar instanceof p6e) {
            p6e p6eVar = (p6e) w6eVar;
            l8j l8jVar = p6eVar.b;
            j8j j8jVar = new j8j(l8jVar.a, l8jVar.b, l8jVar.c);
            return new o6e(U(p6eVar.a), j8jVar, p6eVar.c, j8jVar.c());
        }
        if (w6eVar instanceof n6e) {
            n6e n6eVar = (n6e) w6eVar;
            l8j l8jVar2 = n6eVar.b;
            j8j j8jVar2 = new j8j(l8jVar2.a, l8jVar2.b, l8jVar2.c);
            c7e c7eVarU = U(n6eVar.a);
            double d = n6eVar.c;
            id20 id20VarC = j8jVar2.c();
            gd20 gd20Var = n6eVar.d;
            return new m6e(c7eVarU, j8jVar2, d, id20VarC, new id20(gd20Var.a * 111320.0d, gd20Var.b * 111320.0d, 0.0d));
        }
        if (!(w6eVar instanceof u6e)) {
            k530.a();
            return null;
        }
        u6e u6eVar = (u6e) w6eVar;
        y6e y6eVar = u6eVar.c;
        c7e c7eVarU2 = U(u6eVar.a);
        r6e r6eVar = u6eVar.d;
        if (r6eVar == null) {
            return new s6e(c7eVarU2, u6eVar.b, c7eVarU2.a.c(), T(y6eVar));
        }
        l8j l8jVar3 = r6eVar.a;
        j8j j8jVar3 = new j8j(l8jVar3.a, l8jVar3.b, l8jVar3.c);
        double d2 = u6eVar.b;
        id20 id20VarC2 = j8jVar3.c();
        gd20 gd20Var2 = r6eVar.c;
        return new q6e(c7eVarU2, j8jVar3, d2, id20VarC2, new id20(gd20Var2.a * 111320.0d, gd20Var2.b * 111320.0d, 0.0d), T(y6eVar));
    }

    public static final x6e T(y6e y6eVar) {
        int i = ynw.a[y6eVar.ordinal()];
        if (i == 1) {
            return x6e.OUT_OF_ORDER;
        }
        if (i == 2) {
            return x6e.UNDER_MINIMUM_DISTANCE_THRESHOLD;
        }
        if (i == 3) {
            return x6e.UNDER_LOCATION_COUNT_RECEIVED_THRESHOLD;
        }
        if (i == 4) {
            return x6e.INCREASING_LOOKAHEAD_BUFFER;
        }
        if (i == 5) {
            return x6e.INVALID_ACCURACY;
        }
        k530.a();
        return null;
    }

    public static final c7e U(d7e d7eVar) {
        l8j l8jVar = d7eVar.a;
        return new c7e(new j8j(l8jVar.a, l8jVar.b, l8jVar.c), d7eVar.b, d7eVar.c, d7eVar.d, d7eVar.e, d7eVar.f, d7eVar.g, d7eVar.h);
    }

    public static final long V(PointF pointF) {
        pointF.getClass();
        float f = pointF.x;
        float f2 = pointF.y;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static String W(float f) {
        return u.i("ResultsBottomSheetOffset(value=", f, ")");
    }

    public static final clz X(q7x q7xVar) {
        q7xVar.getClass();
        if (q7xVar instanceof o7x) {
            return alz.a;
        }
        if (q7xVar instanceof p7x) {
            return new blz(((p7x) q7xVar).a);
        }
        k530.a();
        return null;
    }

    public static final fl00 Y(q7x q7xVar) {
        q7xVar.getClass();
        if (q7xVar instanceof o7x) {
            return dl00.a;
        }
        if (q7xVar instanceof p7x) {
            return new el00(((p7x) q7xVar).b);
        }
        k530.a();
        return null;
    }

    public static boolean Z(View view) {
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getClass().getName().startsWith("androidx.compose.ui")) {
                return true;
            }
        }
        return false;
    }

    public static final void a(Function1 function1, rk5 rk5Var, int i) {
        Function1 function2 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1077880836);
        int i2 = i | (wceVar.j(function2) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            apy apyVar = new apy("Download area (Provincetown, MA)");
            byte b = 14;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new hxn(function2, b);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            apy apyVar2 = new apy("Delete area download");
            boolean z2 = i3 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new hxn(function1, (byte) 15);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            function2 = function1;
            jy9Var.y(apyVar2, null, function0, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s5p(function2, i, (byte) 1);
        }
    }

    public static final void b(Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-608287828);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i | (wceVar.j(function2) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            chg.y.C(new apy("Park, Area and Route Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-1467714801, wceVar, new vv1(function1, function2, b)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r5p(function1, function2, i, (byte) 1);
        }
    }

    public static final void c(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1526902520);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.E;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            l7l l7lVar = l7l.b;
            jy9Var.F(phw.o(l7lVar, 94.0f, 22.0f), 2.0f, false, wceVar, 54, 4);
            jy9Var.F(phw.o(l7lVar, 342.0f, 170.0f), f, false, wceVar, 6, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 7);
        }
    }

    public static final void d(Function2 function2, Function0 function0, rk5 rk5Var, int i) {
        Function2 function3;
        Function0 function1 = function0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2049559788);
        int i2 = i | (wceVar.j(function2) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ia3 ia3Var = jy9.p;
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            owt owtVarB = pwt.b(24.0f);
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(yg8.n(l7lVar, jD, owtVarB), 24.0f, 32.0f);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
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
            ka3 ka3Var = jy9.g;
            o7l o7lVarN = phw.n(yg8.n(l7lVar, vz4.c(l29.d.d(wceVar), 0.08f), pwt.a), 48.0f);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.h(ex8.F, "Verified icon", phw.n(l7lVar, 28.0f), m8g.ExtraLarge, null, wceVar, 3504, 16);
            wceVar.w(true);
            e78.d(wceVar, phw.n(l7lVar, 16.0f));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.trail_details_verified_completed_dialog_header), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.n(l7lVar, 4.0f));
            vlfVar.z(dpy.g(R.string.trail_details_verified_completed_dialog_body, new bpy(R.string.verified_completed_link)), uiy.Size200, null, null, new uhy(3), 0, 0, function2, null, null, wceVar, ((i2 << 21) & 29360128) | 48, 1900);
            wceVar = wceVar;
            e78.d(wceVar, phw.n(l7lVar, 24.0f));
            function3 = function2;
            jy9.r.y(new bpy(R.string.trail_details_verified_completed_dialog_confirm), null, function0, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 3120, 4080);
            function1 = function0;
            wceVar.w(true);
        } else {
            function3 = function2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new af20(function3, function1, i, (byte) 2);
        }
    }

    public static final void e(Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1748718640);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            apy apyVar = new apy("Export Route by Map Id (Lukens Lake)");
            boolean zJ = wceVar.j(context) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new o0o(function1, context, (byte) 9);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s5p(function1, i, (byte) 2);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1218981903);
        if (wceVar.t0(i & 1, i != 0)) {
            ka3 ka3Var = jy9.g;
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            Unit unit = Unit.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = es6.h;
                wceVar.R0(objO0);
            }
            o7l o7lVarA = owx.a(o7lVarD, unit, (PointerInputEventHandler) objO0);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarA, vz4.c(py8.d.d(wceVar), 0.92f), bb20.k);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            hct.k.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 23);
        }
    }

    public static final void g(fqx fqxVar, lp20 lp20Var, onu onuVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        boolean z;
        Unit unit;
        Unit unit2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-842691766);
        int i2 = i | (wceVar2.h(fqxVar) ? 4 : 2) | (wceVar2.h(lp20Var) ? 32 : 16) | (wceVar2.h(onuVar) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192) | (wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar2.t0(i2 & 1, (i2 & 74899) != 74898)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.activity_overview_collectibles);
            riy riyVar = riy.Size200;
            zfx.b.getClass();
            float f = y29.G;
            float f2 = y29.D;
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            vlfVar.y(bpyVar, ut3.I0(l7lVar, f, f, f, f2), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            float f3 = y29.C;
            o7l o7lVarE = phw.e(ut3.u0(ut3.I0(l7lVar, f, f3, f, y29.E), czg.Min), 1.0f);
            idu iduVarA = hdu.a(new j42(f3, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            kdu kduVar = kdu.a;
            if (lp20Var == null) {
                wceVar.F0(2049309210);
                wceVar.w(false);
                z = true;
                unit = null;
            } else {
                wceVar.F0(2049309211);
                z = true;
                onuVar.f(lp20Var, function1, kduVar.a(1.0f, l7lVar, true), wceVar, ((i2 >> 9) & SyslogConstants.LOG_ALERT) | ((i2 << 3) & 7168));
                wceVar.w(false);
                unit = Unit.a;
            }
            if (unit == null) {
                wceVar.F0(-1735001749);
                e78.d(wceVar, kduVar.a(1.0f, l7lVar, z));
            } else {
                wceVar.F0(-1735008786);
            }
            wceVar.w(false);
            if (fqxVar == null) {
                wceVar.F0(2049579437);
                wceVar.w(false);
                unit2 = null;
            } else {
                wceVar.F0(2049579438);
                xfj.b(fqxVar.a, fqxVar.b, function0, phw.c(kduVar.a(1.0f, r2, z), 1.0f), wceVar, (i2 >> 3) & 896);
                wceVar.w(false);
                unit2 = Unit.a;
            }
            if (unit2 == null) {
                wceVar.F0(-1734989653);
                e78.d(wceVar, kduVar.a(1.0f, r2, z));
            } else {
                wceVar.F0(-1735000100);
            }
            wceVar.w(false);
            wceVar.w(z);
            wceVar.w(z);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new row(fqxVar, lp20Var, onuVar, function0, function1, o7lVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01de  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:120:0x0214  */
    /* JADX WARN: Code duplicated, block: B:123:0x022a  */
    /* JADX WARN: Code duplicated, block: B:126:0x026c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0270  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:150:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x011f  */
    /* JADX WARN: Code duplicated, block: B:82:0x012a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0137  */
    /* JADX WARN: Code duplicated, block: B:88:0x014a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0186  */
    /* JADX WARN: Code duplicated, block: B:92:0x0188  */
    /* JADX WARN: Code duplicated, block: B:96:0x0191  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    public static final void h(Object obj, Object obj2, o7l o7lVar, boolean z, Function0 function0, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        Function1 function2;
        boolean z2;
        Function1 function3;
        f6s f6sVarE;
        byte b;
        pk5 pk5Var;
        Function1 function4;
        j39 j39Var;
        Object objO0;
        e21 e21Var;
        Object objO1;
        Object objO2;
        hqw hqwVar;
        Object objO3;
        uhl uhlVar;
        Continuation continuation;
        boolean z3;
        Object objO4;
        int i4;
        boolean z4;
        Object objO5;
        Continuation continuation2;
        boolean z5;
        Object objO6;
        hqw hqwVar2;
        boolean zH;
        Object objO7;
        Object objO8;
        vuh vuhVar;
        boolean z6;
        Object objO9;
        uhl uhlVar2;
        Object value;
        Object objO10;
        int i5;
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1002318472);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(obj) : wceVar.j(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? wceVar.h(obj2) : wceVar.j(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(function0) ? 16384 : 8192;
        }
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((196608 & i) == 0) {
                function2 = function1;
                i3 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            if ((1572864 & i) == 0) {
                if (wceVar.j(gh5Var)) {
                    i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            if ((599187 & i3) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i3 & 1, z2)) {
                b = 23;
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO10 = wceVar.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new bek(b);
                        wceVar.R0(objO10);
                    }
                    function4 = (Function1) objO10;
                } else {
                    function4 = function2;
                }
                j39Var = (j39) wceVar.n(lm5.h);
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    mp9 mp9Var = mp9.Collapsed;
                    bek bekVar = new bek((byte) 24);
                    w01 w01Var = new w01(j39Var, (byte) 1);
                    j210 j210VarO0 = uq50.o0(0, 0, null, 7);
                    ch8 ch8VarE = uq50.E();
                    z9 z9Var = new z9((byte) 23);
                    e21 e21Var2 = new e21(mp9Var);
                    e21Var2.a = z9Var;
                    e21Var2.b = bekVar;
                    e21Var2.c = w01Var;
                    e21Var2.d = j210VarO0;
                    e21Var2.e = ch8VarE;
                    wceVar.R0(e21Var2);
                    objO0 = e21Var2;
                }
                e21Var = (e21) objO0;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = u.d(wceVar);
                }
                lgl lglVar = (lgl) objO1;
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = b.b(0);
                    wceVar.R0(objO2);
                }
                hqwVar = (hqw) objO2;
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = b.d(Boolean.FALSE, vlfVar);
                    wceVar.R0(objO3);
                }
                uhlVar = (uhl) objO3;
                els elsVar = new els();
                isg.f(Unit.a, new f3b(elsVar, (byte) 1), wceVar);
                continuation = null;
                isg.k(wceVar, lglVar, new a01((Object) lglVar, (Object) e21Var, (Object) elsVar, (Object) function0, (Continuation) null, (byte) 24));
                Boolean boolValueOf = Boolean.valueOf(z);
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO4 = wceVar.o0();
                if (z3 || objO4 == pk5Var) {
                    objO4 = new a10((Object) e21Var, z, continuation, (byte) 9);
                    wceVar.R0(objO4);
                }
                isg.k(wceVar, boolValueOf, (Function2) objO4);
                Integer numValueOf = Integer.valueOf(hqwVar.g());
                Boolean bool = (Boolean) uhlVar.getValue();
                bool.getClass();
                i4 = 458752 & i3;
                if (i4 == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO5 = wceVar.o0();
                if (!z4 || objO5 == pk5Var) {
                    continuation2 = null;
                    objO5 = new zj7(function4, hqwVar, uhlVar, continuation2, (byte) 1);
                    wceVar.R0(objO5);
                } else {
                    continuation2 = null;
                }
                isg.m(numValueOf, bool, (Function2) objO5, wceVar);
                if (i4 == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO6 = wceVar.o0();
                if (!z5 || objO6 == pk5Var) {
                    Function1 function5 = function4;
                    objO6 = new n0j(e21Var, function5, hqwVar, continuation2, (byte) 23);
                    function4 = function5;
                    hqwVar2 = hqwVar;
                    wceVar.R0(objO6);
                } else {
                    hqwVar2 = hqwVar;
                }
                isg.k(wceVar, e21Var, (Function2) objO6);
                zH = wceVar.h(j39Var);
                objO7 = wceVar.o0();
                if (zH || objO7 == pk5Var) {
                    objO7 = new voi((Object) j39Var, (Object) e21Var, (Object) hqwVar2, (byte) 11);
                    wceVar.R0(objO7);
                }
                o7l o7lVarN0 = cn3.n0(o7lVar, (Function1) objO7);
                objO8 = wceVar.o0();
                if (objO8 == pk5Var) {
                    objO8 = new h4l(e21Var, (byte) 0);
                    wceVar.R0(objO8);
                }
                o7l o7lVarV = j62.v(ln1.o0(o7lVarN0, (Function1) objO8), e21Var, lbo.Vertical, false, lglVar, null, 52);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarV);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                if ((i3 & SyslogConstants.LOG_ALERT) != 32 || ((i3 & 64) != 0 && wceVar.h(obj2))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO9 = wceVar.o0();
                if (z6 || objO9 == pk5Var) {
                    objO9 = b.d(obj2, vlfVar);
                    wceVar.R0(objO9);
                }
                uhlVar2 = (uhl) objO9;
                if (obj != null) {
                    uhlVar2.setValue(obj);
                }
                value = uhlVar2.getValue();
                if (value == null) {
                    wceVar.F0(-2135393816);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-2135393815);
                    gh5Var.invoke(value, wceVar, Integer.valueOf((i3 & 8) | ((i3 >> 15) & SyslogConstants.LOG_ALERT)));
                    wceVar.w(false);
                }
                wceVar.w(true);
                function3 = function4;
            } else {
                wceVar.w0();
                function3 = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ow2(obj, obj2, o7lVar, z, function0, function3, gh5Var, i, i2);
            }
        }
        i3 |= 196608;
        function2 = function1;
        if ((1572864 & i) == 0) {
            if (wceVar.j(gh5Var)) {
                i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i5 = 524288;
            }
            i3 |= i5;
        }
        if ((599187 & i3) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i3 & 1, z2)) {
            b = 23;
            pk5Var = qk5.a;
            if (i6 != 0) {
                objO10 = wceVar.o0();
                if (objO10 == pk5Var) {
                    objO10 = new bek(b);
                    wceVar.R0(objO10);
                }
                function4 = (Function1) objO10;
            } else {
                function4 = function2;
            }
            j39Var = (j39) wceVar.n(lm5.h);
            objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                mp9 mp9Var2 = mp9.Collapsed;
                bek bekVar2 = new bek((byte) 24);
                w01 w01Var2 = new w01(j39Var, (byte) 1);
                j210 j210VarO1 = uq50.o0(0, 0, null, 7);
                ch8 ch8VarE2 = uq50.E();
                z9 z9Var2 = new z9((byte) 23);
                e21 e21Var3 = new e21(mp9Var2);
                e21Var3.a = z9Var2;
                e21Var3.b = bekVar2;
                e21Var3.c = w01Var2;
                e21Var3.d = j210VarO1;
                e21Var3.e = ch8VarE2;
                wceVar.R0(e21Var3);
                objO0 = e21Var3;
            }
            e21Var = (e21) objO0;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = u.d(wceVar);
            }
            lgl lglVar2 = (lgl) objO1;
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = b.b(0);
                wceVar.R0(objO2);
            }
            hqwVar = (hqw) objO2;
            objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO3);
            }
            uhlVar = (uhl) objO3;
            els elsVar2 = new els();
            isg.f(Unit.a, new f3b(elsVar2, (byte) 1), wceVar);
            continuation = null;
            isg.k(wceVar, lglVar2, new a01((Object) lglVar2, (Object) e21Var, (Object) elsVar2, (Object) function0, (Continuation) null, (byte) 24));
            Boolean boolValueOf2 = Boolean.valueOf(z);
            if ((i3 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO4 = wceVar.o0();
            if (z3) {
                objO4 = new a10((Object) e21Var, z, continuation, (byte) 9);
                wceVar.R0(objO4);
            } else {
                objO4 = new a10((Object) e21Var, z, continuation, (byte) 9);
                wceVar.R0(objO4);
            }
            isg.k(wceVar, boolValueOf2, (Function2) objO4);
            Integer numValueOf2 = Integer.valueOf(hqwVar.g());
            Boolean bool2 = (Boolean) uhlVar.getValue();
            bool2.getClass();
            i4 = 458752 & i3;
            if (i4 == 131072) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO5 = wceVar.o0();
            if (z4) {
                continuation2 = null;
                objO5 = new zj7(function4, hqwVar, uhlVar, continuation2, (byte) 1);
                wceVar.R0(objO5);
            } else {
                continuation2 = null;
                objO5 = new zj7(function4, hqwVar, uhlVar, continuation2, (byte) 1);
                wceVar.R0(objO5);
            }
            isg.m(numValueOf2, bool2, (Function2) objO5, wceVar);
            if (i4 == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            objO6 = wceVar.o0();
            if (z5) {
                Function1 function6 = function4;
                objO6 = new n0j(e21Var, function6, hqwVar, continuation2, (byte) 23);
                function4 = function6;
                hqwVar2 = hqwVar;
                wceVar.R0(objO6);
            } else {
                Function1 function7 = function4;
                objO6 = new n0j(e21Var, function7, hqwVar, continuation2, (byte) 23);
                function4 = function7;
                hqwVar2 = hqwVar;
                wceVar.R0(objO6);
            }
            isg.k(wceVar, e21Var, (Function2) objO6);
            zH = wceVar.h(j39Var);
            objO7 = wceVar.o0();
            if (zH) {
                objO7 = new voi((Object) j39Var, (Object) e21Var, (Object) hqwVar2, (byte) 11);
                wceVar.R0(objO7);
            } else {
                objO7 = new voi((Object) j39Var, (Object) e21Var, (Object) hqwVar2, (byte) 11);
                wceVar.R0(objO7);
            }
            o7l o7lVarN1 = cn3.n0(o7lVar, (Function1) objO7);
            objO8 = wceVar.o0();
            if (objO8 == pk5Var) {
                objO8 = new h4l(e21Var, (byte) 0);
                wceVar.R0(objO8);
            }
            o7l o7lVarV2 = j62.v(ln1.o0(o7lVarN1, (Function1) objO8), e21Var, lbo.Vertical, false, lglVar2, null, 52);
            mok mokVarC2 = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarV2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            if ((i3 & SyslogConstants.LOG_ALERT) != 32) {
                z6 = true;
            } else {
                z6 = true;
            }
            objO9 = wceVar.o0();
            if (z6) {
                objO9 = b.d(obj2, vlfVar);
                wceVar.R0(objO9);
            } else {
                objO9 = b.d(obj2, vlfVar);
                wceVar.R0(objO9);
            }
            uhlVar2 = (uhl) objO9;
            if (obj != null) {
                uhlVar2.setValue(obj);
            }
            value = uhlVar2.getValue();
            if (value == null) {
                wceVar.F0(-2135393816);
                wceVar.w(false);
            } else {
                wceVar.F0(-2135393815);
                gh5Var.invoke(value, wceVar, Integer.valueOf((i3 & 8) | ((i3 >> 15) & SyslogConstants.LOG_ALERT)));
                wceVar.w(false);
            }
            wceVar.w(true);
            function3 = function4;
        } else {
            wceVar.w0();
            function3 = function2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ow2(obj, obj2, o7lVar, z, function0, function3, gh5Var, i, i2);
        }
    }

    public static final void i(d17 d17Var, Function1 function1, rk5 rk5Var, int i) {
        d17 d17Var2;
        d17Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(872277610);
        byte b = 2;
        int i2 = (wceVar.h(d17Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new m4m((byte) 4);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new ksk(function1, (byte) 23);
                wceVar.R0(objO1);
            }
            Function0 function2 = (Function0) objO1;
            boolean z2 = i3 == 32;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new g5m(function1, (byte) 3);
                wceVar.R0(objO2);
            }
            d17Var2 = d17Var;
            iym.f(d17Var2, function0, function2, (Function1) objO2, wceVar, (i2 & 14) | 48);
        } else {
            d17Var2 = d17Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(d17Var2, function1, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0280  */
    /* JADX WARN: Code duplicated, block: B:110:0x0288  */
    /* JADX WARN: Code duplicated, block: B:114:0x0290  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:51:0x0129  */
    /* JADX WARN: Code duplicated, block: B:54:0x0130  */
    /* JADX WARN: Code duplicated, block: B:57:0x0135  */
    /* JADX WARN: Code duplicated, block: B:58:0x0138  */
    /* JADX WARN: Code duplicated, block: B:62:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0171  */
    /* JADX WARN: Code duplicated, block: B:66:0x0178 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0204 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x020a  */
    /* JADX WARN: Code duplicated, block: B:94:0x023c  */
    /* JADX WARN: Code duplicated, block: B:95:0x023f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0246  */
    public static final void j(Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        Function1 function3;
        pk5 pk5Var;
        pk5 pk5Var2;
        boolean z;
        Object objO0;
        pk5 pk5Var3;
        pk5 pk5Var4;
        boolean z2;
        Object objO1;
        pk5 pk5Var5;
        pk5 pk5Var6;
        int i2;
        boolean z3;
        Object objO2;
        boolean z4;
        Object objO3;
        pk5 pk5Var7;
        boolean z5;
        Object objO4;
        pk5 pk5Var8;
        boolean z6;
        Object objO5;
        pk5 pk5Var9;
        boolean z7;
        Object objO6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-795296859);
        int i3 = i | (wceVar.j(function1) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            jy9 jy9Var = jy9.r;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            apy apyVar = new apy("Start Other Park Download (Yosemite)");
            int i4 = i3 & 14;
            boolean z8 = i4 == 4;
            Object objO7 = wceVar.o0();
            pk5 pk5Var10 = qk5.a;
            if (z8 || objO7 == pk5Var10) {
                objO7 = new hxn(function1, (byte) 5);
                wceVar.R0(objO7);
            }
            jy9Var.y(apyVar, null, (Function0) objO7, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            apy apyVar2 = new apy("Pre-cache Photos (Yosemite)");
            boolean z9 = i4 == 4;
            Object objO8 = wceVar.o0();
            if (z9) {
                pk5Var = pk5Var10;
            } else {
                pk5Var = pk5Var10;
                if (objO8 == pk5Var) {
                }
                pk5Var2 = pk5Var;
                jy9Var.y(apyVar2, null, (Function0) objO8, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                apy apyVar3 = new apy("Cancel Other Park Download (Yosemite)");
                if (i4 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objO0 = wceVar.o0();
                if (z) {
                    pk5Var3 = pk5Var2;
                } else {
                    pk5Var3 = pk5Var2;
                    if (objO0 == pk5Var3) {
                    }
                    pk5Var4 = pk5Var3;
                    jy9Var.y(apyVar3, null, (Function0) objO0, o7lVarE3, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                    apy apyVar4 = new apy("DELETE Park Download (Yosemite)");
                    if (i4 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z2) {
                        pk5Var5 = pk5Var4;
                    } else {
                        pk5Var5 = pk5Var4;
                        if (objO1 == pk5Var5) {
                        }
                        pk5Var6 = pk5Var5;
                        jy9Var.y(apyVar4, null, (Function0) objO1, o7lVarE4, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE5 = phw.e(l7lVar, 1.0f);
                        apy apyVar5 = new apy("Open Park (Yosemite)");
                        i2 = i3 & SyslogConstants.LOG_ALERT;
                        if (i2 == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objO2 = wceVar.o0();
                        if (z3 || objO2 == pk5Var6) {
                            objO2 = new hxn(function2, (byte) 9);
                            wceVar.R0(objO2);
                        }
                        jy9Var.y(apyVar5, null, (Function0) objO2, o7lVarE5, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE6 = phw.e(l7lVar, 1.0f);
                        apy apyVar6 = new apy("Open Non-Downloadable Park (Bluffs Regional Park)");
                        if (i2 == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objO3 = wceVar.o0();
                        if (z4) {
                            pk5Var7 = pk5Var6;
                        } else {
                            pk5Var7 = pk5Var6;
                            if (objO3 == pk5Var7) {
                            }
                            jy9Var.y(apyVar6, null, (Function0) objO3, o7lVarE6, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                            o7l o7lVarE7 = phw.e(l7lVar, 1.0f);
                            apy apyVar7 = new apy("Start observer for trail in Yosemite");
                            if (i4 == 4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objO4 = wceVar.o0();
                            if (z5 || objO4 == pk5Var7) {
                                objO4 = new hxn(function1, (byte) 11);
                                wceVar.R0(objO4);
                            }
                            pk5Var8 = pk5Var7;
                            jy9Var.y(apyVar7, null, (Function0) objO4, o7lVarE7, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                            o7l o7lVarE8 = phw.e(l7lVar, 1.0f);
                            apy apyVar8 = new apy("Print Trails In Yosemite");
                            if (i4 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objO5 = wceVar.o0();
                            if (z6) {
                                pk5Var9 = pk5Var8;
                            } else {
                                pk5Var9 = pk5Var8;
                                if (objO5 == pk5Var9) {
                                }
                                pk5 pk5Var11 = pk5Var9;
                                jy9Var.y(apyVar8, null, (Function0) objO5, o7lVarE8, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                                o7l o7lVarE9 = phw.e(l7lVar, 1.0f);
                                apy apyVar9 = new apy("Print park summaries for a yosemite trail");
                                z7 = i4 == 4;
                                objO6 = wceVar.o0();
                                if (!z7 || objO6 == pk5Var11) {
                                    function3 = function1;
                                    objO6 = new hxn(function3, HttpConstants.CR);
                                    wceVar.R0(objO6);
                                } else {
                                    function3 = function1;
                                }
                                jy9Var.y(apyVar9, null, (Function0) objO6, o7lVarE9, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                            }
                            objO5 = new hxn(function1, (byte) 12);
                            wceVar.R0(objO5);
                            pk5 pk5Var12 = pk5Var9;
                            jy9Var.y(apyVar8, null, (Function0) objO5, o7lVarE8, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                            o7l o7lVarE10 = phw.e(l7lVar, 1.0f);
                            apy apyVar10 = new apy("Print park summaries for a yosemite trail");
                            if (i4 == 4) {
                            }
                            objO6 = wceVar.o0();
                            if (z7) {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            } else {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            }
                            jy9Var.y(apyVar10, null, (Function0) objO6, o7lVarE10, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        }
                        objO3 = new hxn(function2, (byte) 10);
                        wceVar.R0(objO3);
                        jy9Var.y(apyVar6, null, (Function0) objO3, o7lVarE6, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE11 = phw.e(l7lVar, 1.0f);
                        apy apyVar11 = new apy("Start observer for trail in Yosemite");
                        if (i4 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO4 = wceVar.o0();
                        if (z5) {
                            objO4 = new hxn(function1, (byte) 11);
                            wceVar.R0(objO4);
                        } else {
                            objO4 = new hxn(function1, (byte) 11);
                            wceVar.R0(objO4);
                        }
                        pk5Var8 = pk5Var7;
                        jy9Var.y(apyVar11, null, (Function0) objO4, o7lVarE11, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE12 = phw.e(l7lVar, 1.0f);
                        apy apyVar12 = new apy("Print Trails In Yosemite");
                        if (i4 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO5 = wceVar.o0();
                        if (z6) {
                            pk5Var9 = pk5Var8;
                            if (objO5 == pk5Var9) {
                            }
                            pk5 pk5Var13 = pk5Var9;
                            jy9Var.y(apyVar12, null, (Function0) objO5, o7lVarE12, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                            o7l o7lVarE13 = phw.e(l7lVar, 1.0f);
                            apy apyVar13 = new apy("Print park summaries for a yosemite trail");
                            if (i4 == 4) {
                            }
                            objO6 = wceVar.o0();
                            if (z7) {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            } else {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            }
                            jy9Var.y(apyVar13, null, (Function0) objO6, o7lVarE13, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        } else {
                            pk5Var9 = pk5Var8;
                        }
                        objO5 = new hxn(function1, (byte) 12);
                        wceVar.R0(objO5);
                        pk5 pk5Var14 = pk5Var9;
                        jy9Var.y(apyVar12, null, (Function0) objO5, o7lVarE12, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE14 = phw.e(l7lVar, 1.0f);
                        apy apyVar14 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar14, null, (Function0) objO6, o7lVarE14, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    }
                    objO1 = new hxn(function1, (byte) 8);
                    wceVar.R0(objO1);
                    pk5Var6 = pk5Var5;
                    jy9Var.y(apyVar4, null, (Function0) objO1, o7lVarE4, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE15 = phw.e(l7lVar, 1.0f);
                    apy apyVar15 = new apy("Open Park (Yosemite)");
                    i2 = i3 & SyslogConstants.LOG_ALERT;
                    if (i2 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = wceVar.o0();
                    if (z3) {
                        objO2 = new hxn(function2, (byte) 9);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new hxn(function2, (byte) 9);
                        wceVar.R0(objO2);
                    }
                    jy9Var.y(apyVar15, null, (Function0) objO2, o7lVarE15, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE16 = phw.e(l7lVar, 1.0f);
                    apy apyVar16 = new apy("Open Non-Downloadable Park (Bluffs Regional Park)");
                    if (i2 == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO3 = wceVar.o0();
                    if (z4) {
                        pk5Var7 = pk5Var6;
                        if (objO3 == pk5Var7) {
                        }
                        jy9Var.y(apyVar16, null, (Function0) objO3, o7lVarE16, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE17 = phw.e(l7lVar, 1.0f);
                        apy apyVar17 = new apy("Start observer for trail in Yosemite");
                        if (i4 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO4 = wceVar.o0();
                        if (z5) {
                            objO4 = new hxn(function1, (byte) 11);
                            wceVar.R0(objO4);
                        } else {
                            objO4 = new hxn(function1, (byte) 11);
                            wceVar.R0(objO4);
                        }
                        pk5Var8 = pk5Var7;
                        jy9Var.y(apyVar17, null, (Function0) objO4, o7lVarE17, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE18 = phw.e(l7lVar, 1.0f);
                        apy apyVar18 = new apy("Print Trails In Yosemite");
                        if (i4 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO5 = wceVar.o0();
                        if (z6) {
                            pk5Var9 = pk5Var8;
                            if (objO5 == pk5Var9) {
                            }
                            pk5 pk5Var15 = pk5Var9;
                            jy9Var.y(apyVar18, null, (Function0) objO5, o7lVarE18, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                            o7l o7lVarE19 = phw.e(l7lVar, 1.0f);
                            apy apyVar19 = new apy("Print park summaries for a yosemite trail");
                            if (i4 == 4) {
                            }
                            objO6 = wceVar.o0();
                            if (z7) {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            } else {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            }
                            jy9Var.y(apyVar19, null, (Function0) objO6, o7lVarE19, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        } else {
                            pk5Var9 = pk5Var8;
                        }
                        objO5 = new hxn(function1, (byte) 12);
                        wceVar.R0(objO5);
                        pk5 pk5Var16 = pk5Var9;
                        jy9Var.y(apyVar18, null, (Function0) objO5, o7lVarE18, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE110 = phw.e(l7lVar, 1.0f);
                        apy apyVar110 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar110, null, (Function0) objO6, o7lVarE110, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var7 = pk5Var6;
                    }
                    objO3 = new hxn(function2, (byte) 10);
                    wceVar.R0(objO3);
                    jy9Var.y(apyVar16, null, (Function0) objO3, o7lVarE16, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE111 = phw.e(l7lVar, 1.0f);
                    apy apyVar111 = new apy("Start observer for trail in Yosemite");
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z5) {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    }
                    pk5Var8 = pk5Var7;
                    jy9Var.y(apyVar111, null, (Function0) objO4, o7lVarE111, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE112 = phw.e(l7lVar, 1.0f);
                    apy apyVar112 = new apy("Print Trails In Yosemite");
                    if (i4 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z6) {
                        pk5Var9 = pk5Var8;
                        if (objO5 == pk5Var9) {
                        }
                        pk5 pk5Var17 = pk5Var9;
                        jy9Var.y(apyVar112, null, (Function0) objO5, o7lVarE112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE113 = phw.e(l7lVar, 1.0f);
                        apy apyVar113 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar113, null, (Function0) objO6, o7lVarE113, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var9 = pk5Var8;
                    }
                    objO5 = new hxn(function1, (byte) 12);
                    wceVar.R0(objO5);
                    pk5 pk5Var18 = pk5Var9;
                    jy9Var.y(apyVar112, null, (Function0) objO5, o7lVarE112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE114 = phw.e(l7lVar, 1.0f);
                    apy apyVar114 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar114, null, (Function0) objO6, o7lVarE114, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                }
                objO0 = new hxn(function1, (byte) 7);
                wceVar.R0(objO0);
                pk5Var4 = pk5Var3;
                jy9Var.y(apyVar3, null, (Function0) objO0, o7lVarE3, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE20 = phw.e(l7lVar, 1.0f);
                apy apyVar20 = new apy("DELETE Park Download (Yosemite)");
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO1 = wceVar.o0();
                if (z2) {
                    pk5Var5 = pk5Var4;
                    if (objO1 == pk5Var5) {
                    }
                    pk5Var6 = pk5Var5;
                    jy9Var.y(apyVar20, null, (Function0) objO1, o7lVarE20, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE115 = phw.e(l7lVar, 1.0f);
                    apy apyVar115 = new apy("Open Park (Yosemite)");
                    i2 = i3 & SyslogConstants.LOG_ALERT;
                    if (i2 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = wceVar.o0();
                    if (z3) {
                        objO2 = new hxn(function2, (byte) 9);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new hxn(function2, (byte) 9);
                        wceVar.R0(objO2);
                    }
                    jy9Var.y(apyVar115, null, (Function0) objO2, o7lVarE115, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE116 = phw.e(l7lVar, 1.0f);
                    apy apyVar116 = new apy("Open Non-Downloadable Park (Bluffs Regional Park)");
                    if (i2 == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO3 = wceVar.o0();
                    if (z4) {
                        pk5Var7 = pk5Var6;
                        if (objO3 == pk5Var7) {
                        }
                        jy9Var.y(apyVar116, null, (Function0) objO3, o7lVarE116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE117 = phw.e(l7lVar, 1.0f);
                        apy apyVar117 = new apy("Start observer for trail in Yosemite");
                        if (i4 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO4 = wceVar.o0();
                        if (z5) {
                            objO4 = new hxn(function1, (byte) 11);
                            wceVar.R0(objO4);
                        } else {
                            objO4 = new hxn(function1, (byte) 11);
                            wceVar.R0(objO4);
                        }
                        pk5Var8 = pk5Var7;
                        jy9Var.y(apyVar117, null, (Function0) objO4, o7lVarE117, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE118 = phw.e(l7lVar, 1.0f);
                        apy apyVar118 = new apy("Print Trails In Yosemite");
                        if (i4 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO5 = wceVar.o0();
                        if (z6) {
                            pk5Var9 = pk5Var8;
                            if (objO5 == pk5Var9) {
                            }
                            pk5 pk5Var19 = pk5Var9;
                            jy9Var.y(apyVar118, null, (Function0) objO5, o7lVarE118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                            o7l o7lVarE119 = phw.e(l7lVar, 1.0f);
                            apy apyVar119 = new apy("Print park summaries for a yosemite trail");
                            if (i4 == 4) {
                            }
                            objO6 = wceVar.o0();
                            if (z7) {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            } else {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            }
                            jy9Var.y(apyVar119, null, (Function0) objO6, o7lVarE119, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        } else {
                            pk5Var9 = pk5Var8;
                        }
                        objO5 = new hxn(function1, (byte) 12);
                        wceVar.R0(objO5);
                        pk5 pk5Var110 = pk5Var9;
                        jy9Var.y(apyVar118, null, (Function0) objO5, o7lVarE118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE1110 = phw.e(l7lVar, 1.0f);
                        apy apyVar1110 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar1110, null, (Function0) objO6, o7lVarE1110, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var7 = pk5Var6;
                    }
                    objO3 = new hxn(function2, (byte) 10);
                    wceVar.R0(objO3);
                    jy9Var.y(apyVar116, null, (Function0) objO3, o7lVarE116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1111 = phw.e(l7lVar, 1.0f);
                    apy apyVar1111 = new apy("Start observer for trail in Yosemite");
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z5) {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    }
                    pk5Var8 = pk5Var7;
                    jy9Var.y(apyVar1111, null, (Function0) objO4, o7lVarE1111, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1112 = phw.e(l7lVar, 1.0f);
                    apy apyVar1112 = new apy("Print Trails In Yosemite");
                    if (i4 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z6) {
                        pk5Var9 = pk5Var8;
                        if (objO5 == pk5Var9) {
                        }
                        pk5 pk5Var111 = pk5Var9;
                        jy9Var.y(apyVar1112, null, (Function0) objO5, o7lVarE1112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE1113 = phw.e(l7lVar, 1.0f);
                        apy apyVar1113 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar1113, null, (Function0) objO6, o7lVarE1113, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var9 = pk5Var8;
                    }
                    objO5 = new hxn(function1, (byte) 12);
                    wceVar.R0(objO5);
                    pk5 pk5Var112 = pk5Var9;
                    jy9Var.y(apyVar1112, null, (Function0) objO5, o7lVarE1112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1114 = phw.e(l7lVar, 1.0f);
                    apy apyVar1114 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar1114, null, (Function0) objO6, o7lVarE1114, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var5 = pk5Var4;
                }
                objO1 = new hxn(function1, (byte) 8);
                wceVar.R0(objO1);
                pk5Var6 = pk5Var5;
                jy9Var.y(apyVar20, null, (Function0) objO1, o7lVarE20, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE1115 = phw.e(l7lVar, 1.0f);
                apy apyVar1115 = new apy("Open Park (Yosemite)");
                i2 = i3 & SyslogConstants.LOG_ALERT;
                if (i2 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = wceVar.o0();
                if (z3) {
                    objO2 = new hxn(function2, (byte) 9);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new hxn(function2, (byte) 9);
                    wceVar.R0(objO2);
                }
                jy9Var.y(apyVar1115, null, (Function0) objO2, o7lVarE1115, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE1116 = phw.e(l7lVar, 1.0f);
                apy apyVar1116 = new apy("Open Non-Downloadable Park (Bluffs Regional Park)");
                if (i2 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO3 = wceVar.o0();
                if (z4) {
                    pk5Var7 = pk5Var6;
                    if (objO3 == pk5Var7) {
                    }
                    jy9Var.y(apyVar1116, null, (Function0) objO3, o7lVarE1116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1117 = phw.e(l7lVar, 1.0f);
                    apy apyVar1117 = new apy("Start observer for trail in Yosemite");
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z5) {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    }
                    pk5Var8 = pk5Var7;
                    jy9Var.y(apyVar1117, null, (Function0) objO4, o7lVarE1117, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1118 = phw.e(l7lVar, 1.0f);
                    apy apyVar1118 = new apy("Print Trails In Yosemite");
                    if (i4 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z6) {
                        pk5Var9 = pk5Var8;
                        if (objO5 == pk5Var9) {
                        }
                        pk5 pk5Var113 = pk5Var9;
                        jy9Var.y(apyVar1118, null, (Function0) objO5, o7lVarE1118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE1119 = phw.e(l7lVar, 1.0f);
                        apy apyVar1119 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar1119, null, (Function0) objO6, o7lVarE1119, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var9 = pk5Var8;
                    }
                    objO5 = new hxn(function1, (byte) 12);
                    wceVar.R0(objO5);
                    pk5 pk5Var114 = pk5Var9;
                    jy9Var.y(apyVar1118, null, (Function0) objO5, o7lVarE1118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE11110 = phw.e(l7lVar, 1.0f);
                    apy apyVar11110 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar11110, null, (Function0) objO6, o7lVarE11110, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var7 = pk5Var6;
                }
                objO3 = new hxn(function2, (byte) 10);
                wceVar.R0(objO3);
                jy9Var.y(apyVar1116, null, (Function0) objO3, o7lVarE1116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE11111 = phw.e(l7lVar, 1.0f);
                apy apyVar11111 = new apy("Start observer for trail in Yosemite");
                if (i4 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = wceVar.o0();
                if (z5) {
                    objO4 = new hxn(function1, (byte) 11);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new hxn(function1, (byte) 11);
                    wceVar.R0(objO4);
                }
                pk5Var8 = pk5Var7;
                jy9Var.y(apyVar11111, null, (Function0) objO4, o7lVarE11111, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE11112 = phw.e(l7lVar, 1.0f);
                apy apyVar11112 = new apy("Print Trails In Yosemite");
                if (i4 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO5 = wceVar.o0();
                if (z6) {
                    pk5Var9 = pk5Var8;
                    if (objO5 == pk5Var9) {
                    }
                    pk5 pk5Var115 = pk5Var9;
                    jy9Var.y(apyVar11112, null, (Function0) objO5, o7lVarE11112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE11113 = phw.e(l7lVar, 1.0f);
                    apy apyVar11113 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar11113, null, (Function0) objO6, o7lVarE11113, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var9 = pk5Var8;
                }
                objO5 = new hxn(function1, (byte) 12);
                wceVar.R0(objO5);
                pk5 pk5Var116 = pk5Var9;
                jy9Var.y(apyVar11112, null, (Function0) objO5, o7lVarE11112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE11114 = phw.e(l7lVar, 1.0f);
                apy apyVar11114 = new apy("Print park summaries for a yosemite trail");
                if (i4 == 4) {
                }
                objO6 = wceVar.o0();
                if (z7) {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                } else {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                }
                jy9Var.y(apyVar11114, null, (Function0) objO6, o7lVarE11114, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            }
            objO8 = new hxn(function1, (byte) 6);
            wceVar.R0(objO8);
            pk5Var2 = pk5Var;
            jy9Var.y(apyVar2, null, (Function0) objO8, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE21 = phw.e(l7lVar, 1.0f);
            apy apyVar21 = new apy("Cancel Other Park Download (Yosemite)");
            if (i4 == 4) {
                z = true;
            } else {
                z = false;
            }
            objO0 = wceVar.o0();
            if (z) {
                pk5Var3 = pk5Var2;
                if (objO0 == pk5Var3) {
                }
                pk5Var4 = pk5Var3;
                jy9Var.y(apyVar21, null, (Function0) objO0, o7lVarE21, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE22 = phw.e(l7lVar, 1.0f);
                apy apyVar22 = new apy("DELETE Park Download (Yosemite)");
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO1 = wceVar.o0();
                if (z2) {
                    pk5Var5 = pk5Var4;
                    if (objO1 == pk5Var5) {
                    }
                    pk5Var6 = pk5Var5;
                    jy9Var.y(apyVar22, null, (Function0) objO1, o7lVarE22, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE11115 = phw.e(l7lVar, 1.0f);
                    apy apyVar11115 = new apy("Open Park (Yosemite)");
                    i2 = i3 & SyslogConstants.LOG_ALERT;
                    if (i2 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = wceVar.o0();
                    if (z3) {
                        objO2 = new hxn(function2, (byte) 9);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new hxn(function2, (byte) 9);
                        wceVar.R0(objO2);
                    }
                    jy9Var.y(apyVar11115, null, (Function0) objO2, o7lVarE11115, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE11116 = phw.e(l7lVar, 1.0f);
                    apy apyVar11116 = new apy("Open Non-Downloadable Park (Bluffs Regional Park)");
                    if (i2 == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO3 = wceVar.o0();
                    if (z4) {
                        pk5Var7 = pk5Var6;
                        if (objO3 == pk5Var7) {
                        }
                        jy9Var.y(apyVar11116, null, (Function0) objO3, o7lVarE11116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE11117 = phw.e(l7lVar, 1.0f);
                        apy apyVar11117 = new apy("Start observer for trail in Yosemite");
                        if (i4 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO4 = wceVar.o0();
                        if (z5) {
                            objO4 = new hxn(function1, (byte) 11);
                            wceVar.R0(objO4);
                        } else {
                            objO4 = new hxn(function1, (byte) 11);
                            wceVar.R0(objO4);
                        }
                        pk5Var8 = pk5Var7;
                        jy9Var.y(apyVar11117, null, (Function0) objO4, o7lVarE11117, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE11118 = phw.e(l7lVar, 1.0f);
                        apy apyVar11118 = new apy("Print Trails In Yosemite");
                        if (i4 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO5 = wceVar.o0();
                        if (z6) {
                            pk5Var9 = pk5Var8;
                            if (objO5 == pk5Var9) {
                            }
                            pk5 pk5Var117 = pk5Var9;
                            jy9Var.y(apyVar11118, null, (Function0) objO5, o7lVarE11118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                            o7l o7lVarE11119 = phw.e(l7lVar, 1.0f);
                            apy apyVar11119 = new apy("Print park summaries for a yosemite trail");
                            if (i4 == 4) {
                            }
                            objO6 = wceVar.o0();
                            if (z7) {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            } else {
                                function3 = function1;
                                objO6 = new hxn(function3, HttpConstants.CR);
                                wceVar.R0(objO6);
                            }
                            jy9Var.y(apyVar11119, null, (Function0) objO6, o7lVarE11119, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        } else {
                            pk5Var9 = pk5Var8;
                        }
                        objO5 = new hxn(function1, (byte) 12);
                        wceVar.R0(objO5);
                        pk5 pk5Var118 = pk5Var9;
                        jy9Var.y(apyVar11118, null, (Function0) objO5, o7lVarE11118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE111110 = phw.e(l7lVar, 1.0f);
                        apy apyVar111110 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar111110, null, (Function0) objO6, o7lVarE111110, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var7 = pk5Var6;
                    }
                    objO3 = new hxn(function2, (byte) 10);
                    wceVar.R0(objO3);
                    jy9Var.y(apyVar11116, null, (Function0) objO3, o7lVarE11116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE111111 = phw.e(l7lVar, 1.0f);
                    apy apyVar111111 = new apy("Start observer for trail in Yosemite");
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z5) {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    }
                    pk5Var8 = pk5Var7;
                    jy9Var.y(apyVar111111, null, (Function0) objO4, o7lVarE111111, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE111112 = phw.e(l7lVar, 1.0f);
                    apy apyVar111112 = new apy("Print Trails In Yosemite");
                    if (i4 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z6) {
                        pk5Var9 = pk5Var8;
                        if (objO5 == pk5Var9) {
                        }
                        pk5 pk5Var119 = pk5Var9;
                        jy9Var.y(apyVar111112, null, (Function0) objO5, o7lVarE111112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE111113 = phw.e(l7lVar, 1.0f);
                        apy apyVar111113 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar111113, null, (Function0) objO6, o7lVarE111113, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var9 = pk5Var8;
                    }
                    objO5 = new hxn(function1, (byte) 12);
                    wceVar.R0(objO5);
                    pk5 pk5Var1110 = pk5Var9;
                    jy9Var.y(apyVar111112, null, (Function0) objO5, o7lVarE111112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE111114 = phw.e(l7lVar, 1.0f);
                    apy apyVar111114 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar111114, null, (Function0) objO6, o7lVarE111114, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var5 = pk5Var4;
                }
                objO1 = new hxn(function1, (byte) 8);
                wceVar.R0(objO1);
                pk5Var6 = pk5Var5;
                jy9Var.y(apyVar22, null, (Function0) objO1, o7lVarE22, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE111115 = phw.e(l7lVar, 1.0f);
                apy apyVar111115 = new apy("Open Park (Yosemite)");
                i2 = i3 & SyslogConstants.LOG_ALERT;
                if (i2 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = wceVar.o0();
                if (z3) {
                    objO2 = new hxn(function2, (byte) 9);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new hxn(function2, (byte) 9);
                    wceVar.R0(objO2);
                }
                jy9Var.y(apyVar111115, null, (Function0) objO2, o7lVarE111115, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE111116 = phw.e(l7lVar, 1.0f);
                apy apyVar111116 = new apy("Open Non-Downloadable Park (Bluffs Regional Park)");
                if (i2 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO3 = wceVar.o0();
                if (z4) {
                    pk5Var7 = pk5Var6;
                    if (objO3 == pk5Var7) {
                    }
                    jy9Var.y(apyVar111116, null, (Function0) objO3, o7lVarE111116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE111117 = phw.e(l7lVar, 1.0f);
                    apy apyVar111117 = new apy("Start observer for trail in Yosemite");
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z5) {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    }
                    pk5Var8 = pk5Var7;
                    jy9Var.y(apyVar111117, null, (Function0) objO4, o7lVarE111117, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE111118 = phw.e(l7lVar, 1.0f);
                    apy apyVar111118 = new apy("Print Trails In Yosemite");
                    if (i4 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z6) {
                        pk5Var9 = pk5Var8;
                        if (objO5 == pk5Var9) {
                        }
                        pk5 pk5Var1111 = pk5Var9;
                        jy9Var.y(apyVar111118, null, (Function0) objO5, o7lVarE111118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE111119 = phw.e(l7lVar, 1.0f);
                        apy apyVar111119 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar111119, null, (Function0) objO6, o7lVarE111119, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var9 = pk5Var8;
                    }
                    objO5 = new hxn(function1, (byte) 12);
                    wceVar.R0(objO5);
                    pk5 pk5Var1112 = pk5Var9;
                    jy9Var.y(apyVar111118, null, (Function0) objO5, o7lVarE111118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1111110 = phw.e(l7lVar, 1.0f);
                    apy apyVar1111110 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar1111110, null, (Function0) objO6, o7lVarE1111110, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var7 = pk5Var6;
                }
                objO3 = new hxn(function2, (byte) 10);
                wceVar.R0(objO3);
                jy9Var.y(apyVar111116, null, (Function0) objO3, o7lVarE111116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE1111111 = phw.e(l7lVar, 1.0f);
                apy apyVar1111111 = new apy("Start observer for trail in Yosemite");
                if (i4 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = wceVar.o0();
                if (z5) {
                    objO4 = new hxn(function1, (byte) 11);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new hxn(function1, (byte) 11);
                    wceVar.R0(objO4);
                }
                pk5Var8 = pk5Var7;
                jy9Var.y(apyVar1111111, null, (Function0) objO4, o7lVarE1111111, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE1111112 = phw.e(l7lVar, 1.0f);
                apy apyVar1111112 = new apy("Print Trails In Yosemite");
                if (i4 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO5 = wceVar.o0();
                if (z6) {
                    pk5Var9 = pk5Var8;
                    if (objO5 == pk5Var9) {
                    }
                    pk5 pk5Var1113 = pk5Var9;
                    jy9Var.y(apyVar1111112, null, (Function0) objO5, o7lVarE1111112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1111113 = phw.e(l7lVar, 1.0f);
                    apy apyVar1111113 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar1111113, null, (Function0) objO6, o7lVarE1111113, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var9 = pk5Var8;
                }
                objO5 = new hxn(function1, (byte) 12);
                wceVar.R0(objO5);
                pk5 pk5Var1114 = pk5Var9;
                jy9Var.y(apyVar1111112, null, (Function0) objO5, o7lVarE1111112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE1111114 = phw.e(l7lVar, 1.0f);
                apy apyVar1111114 = new apy("Print park summaries for a yosemite trail");
                if (i4 == 4) {
                }
                objO6 = wceVar.o0();
                if (z7) {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                } else {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                }
                jy9Var.y(apyVar1111114, null, (Function0) objO6, o7lVarE1111114, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            } else {
                pk5Var3 = pk5Var2;
            }
            objO0 = new hxn(function1, (byte) 7);
            wceVar.R0(objO0);
            pk5Var4 = pk5Var3;
            jy9Var.y(apyVar21, null, (Function0) objO0, o7lVarE21, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE23 = phw.e(l7lVar, 1.0f);
            apy apyVar23 = new apy("DELETE Park Download (Yosemite)");
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO1 = wceVar.o0();
            if (z2) {
                pk5Var5 = pk5Var4;
                if (objO1 == pk5Var5) {
                }
                pk5Var6 = pk5Var5;
                jy9Var.y(apyVar23, null, (Function0) objO1, o7lVarE23, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE1111115 = phw.e(l7lVar, 1.0f);
                apy apyVar1111115 = new apy("Open Park (Yosemite)");
                i2 = i3 & SyslogConstants.LOG_ALERT;
                if (i2 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = wceVar.o0();
                if (z3) {
                    objO2 = new hxn(function2, (byte) 9);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new hxn(function2, (byte) 9);
                    wceVar.R0(objO2);
                }
                jy9Var.y(apyVar1111115, null, (Function0) objO2, o7lVarE1111115, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE1111116 = phw.e(l7lVar, 1.0f);
                apy apyVar1111116 = new apy("Open Non-Downloadable Park (Bluffs Regional Park)");
                if (i2 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO3 = wceVar.o0();
                if (z4) {
                    pk5Var7 = pk5Var6;
                    if (objO3 == pk5Var7) {
                    }
                    jy9Var.y(apyVar1111116, null, (Function0) objO3, o7lVarE1111116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1111117 = phw.e(l7lVar, 1.0f);
                    apy apyVar1111117 = new apy("Start observer for trail in Yosemite");
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z5) {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new hxn(function1, (byte) 11);
                        wceVar.R0(objO4);
                    }
                    pk5Var8 = pk5Var7;
                    jy9Var.y(apyVar1111117, null, (Function0) objO4, o7lVarE1111117, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE1111118 = phw.e(l7lVar, 1.0f);
                    apy apyVar1111118 = new apy("Print Trails In Yosemite");
                    if (i4 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z6) {
                        pk5Var9 = pk5Var8;
                        if (objO5 == pk5Var9) {
                        }
                        pk5 pk5Var1115 = pk5Var9;
                        jy9Var.y(apyVar1111118, null, (Function0) objO5, o7lVarE1111118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        o7l o7lVarE1111119 = phw.e(l7lVar, 1.0f);
                        apy apyVar1111119 = new apy("Print park summaries for a yosemite trail");
                        if (i4 == 4) {
                        }
                        objO6 = wceVar.o0();
                        if (z7) {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        } else {
                            function3 = function1;
                            objO6 = new hxn(function3, HttpConstants.CR);
                            wceVar.R0(objO6);
                        }
                        jy9Var.y(apyVar1111119, null, (Function0) objO6, o7lVarE1111119, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    } else {
                        pk5Var9 = pk5Var8;
                    }
                    objO5 = new hxn(function1, (byte) 12);
                    wceVar.R0(objO5);
                    pk5 pk5Var1116 = pk5Var9;
                    jy9Var.y(apyVar1111118, null, (Function0) objO5, o7lVarE1111118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE11111110 = phw.e(l7lVar, 1.0f);
                    apy apyVar11111110 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar11111110, null, (Function0) objO6, o7lVarE11111110, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var7 = pk5Var6;
                }
                objO3 = new hxn(function2, (byte) 10);
                wceVar.R0(objO3);
                jy9Var.y(apyVar1111116, null, (Function0) objO3, o7lVarE1111116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE11111111 = phw.e(l7lVar, 1.0f);
                apy apyVar11111111 = new apy("Start observer for trail in Yosemite");
                if (i4 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = wceVar.o0();
                if (z5) {
                    objO4 = new hxn(function1, (byte) 11);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new hxn(function1, (byte) 11);
                    wceVar.R0(objO4);
                }
                pk5Var8 = pk5Var7;
                jy9Var.y(apyVar11111111, null, (Function0) objO4, o7lVarE11111111, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE11111112 = phw.e(l7lVar, 1.0f);
                apy apyVar11111112 = new apy("Print Trails In Yosemite");
                if (i4 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO5 = wceVar.o0();
                if (z6) {
                    pk5Var9 = pk5Var8;
                    if (objO5 == pk5Var9) {
                    }
                    pk5 pk5Var1117 = pk5Var9;
                    jy9Var.y(apyVar11111112, null, (Function0) objO5, o7lVarE11111112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE11111113 = phw.e(l7lVar, 1.0f);
                    apy apyVar11111113 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar11111113, null, (Function0) objO6, o7lVarE11111113, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var9 = pk5Var8;
                }
                objO5 = new hxn(function1, (byte) 12);
                wceVar.R0(objO5);
                pk5 pk5Var1118 = pk5Var9;
                jy9Var.y(apyVar11111112, null, (Function0) objO5, o7lVarE11111112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE11111114 = phw.e(l7lVar, 1.0f);
                apy apyVar11111114 = new apy("Print park summaries for a yosemite trail");
                if (i4 == 4) {
                }
                objO6 = wceVar.o0();
                if (z7) {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                } else {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                }
                jy9Var.y(apyVar11111114, null, (Function0) objO6, o7lVarE11111114, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            } else {
                pk5Var5 = pk5Var4;
            }
            objO1 = new hxn(function1, (byte) 8);
            wceVar.R0(objO1);
            pk5Var6 = pk5Var5;
            jy9Var.y(apyVar23, null, (Function0) objO1, o7lVarE23, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE11111115 = phw.e(l7lVar, 1.0f);
            apy apyVar11111115 = new apy("Open Park (Yosemite)");
            i2 = i3 & SyslogConstants.LOG_ALERT;
            if (i2 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO2 = wceVar.o0();
            if (z3) {
                objO2 = new hxn(function2, (byte) 9);
                wceVar.R0(objO2);
            } else {
                objO2 = new hxn(function2, (byte) 9);
                wceVar.R0(objO2);
            }
            jy9Var.y(apyVar11111115, null, (Function0) objO2, o7lVarE11111115, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE11111116 = phw.e(l7lVar, 1.0f);
            apy apyVar11111116 = new apy("Open Non-Downloadable Park (Bluffs Regional Park)");
            if (i2 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO3 = wceVar.o0();
            if (z4) {
                pk5Var7 = pk5Var6;
                if (objO3 == pk5Var7) {
                }
                jy9Var.y(apyVar11111116, null, (Function0) objO3, o7lVarE11111116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE11111117 = phw.e(l7lVar, 1.0f);
                apy apyVar11111117 = new apy("Start observer for trail in Yosemite");
                if (i4 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = wceVar.o0();
                if (z5) {
                    objO4 = new hxn(function1, (byte) 11);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new hxn(function1, (byte) 11);
                    wceVar.R0(objO4);
                }
                pk5Var8 = pk5Var7;
                jy9Var.y(apyVar11111117, null, (Function0) objO4, o7lVarE11111117, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE11111118 = phw.e(l7lVar, 1.0f);
                apy apyVar11111118 = new apy("Print Trails In Yosemite");
                if (i4 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO5 = wceVar.o0();
                if (z6) {
                    pk5Var9 = pk5Var8;
                    if (objO5 == pk5Var9) {
                    }
                    pk5 pk5Var1119 = pk5Var9;
                    jy9Var.y(apyVar11111118, null, (Function0) objO5, o7lVarE11111118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    o7l o7lVarE11111119 = phw.e(l7lVar, 1.0f);
                    apy apyVar11111119 = new apy("Print park summaries for a yosemite trail");
                    if (i4 == 4) {
                    }
                    objO6 = wceVar.o0();
                    if (z7) {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    } else {
                        function3 = function1;
                        objO6 = new hxn(function3, HttpConstants.CR);
                        wceVar.R0(objO6);
                    }
                    jy9Var.y(apyVar11111119, null, (Function0) objO6, o7lVarE11111119, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    pk5Var9 = pk5Var8;
                }
                objO5 = new hxn(function1, (byte) 12);
                wceVar.R0(objO5);
                pk5 pk5Var11110 = pk5Var9;
                jy9Var.y(apyVar11111118, null, (Function0) objO5, o7lVarE11111118, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE111111110 = phw.e(l7lVar, 1.0f);
                apy apyVar111111110 = new apy("Print park summaries for a yosemite trail");
                if (i4 == 4) {
                }
                objO6 = wceVar.o0();
                if (z7) {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                } else {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                }
                jy9Var.y(apyVar111111110, null, (Function0) objO6, o7lVarE111111110, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            } else {
                pk5Var7 = pk5Var6;
            }
            objO3 = new hxn(function2, (byte) 10);
            wceVar.R0(objO3);
            jy9Var.y(apyVar11111116, null, (Function0) objO3, o7lVarE11111116, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE111111111 = phw.e(l7lVar, 1.0f);
            apy apyVar111111111 = new apy("Start observer for trail in Yosemite");
            if (i4 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            objO4 = wceVar.o0();
            if (z5) {
                objO4 = new hxn(function1, (byte) 11);
                wceVar.R0(objO4);
            } else {
                objO4 = new hxn(function1, (byte) 11);
                wceVar.R0(objO4);
            }
            pk5Var8 = pk5Var7;
            jy9Var.y(apyVar111111111, null, (Function0) objO4, o7lVarE111111111, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE111111112 = phw.e(l7lVar, 1.0f);
            apy apyVar111111112 = new apy("Print Trails In Yosemite");
            if (i4 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            objO5 = wceVar.o0();
            if (z6) {
                pk5Var9 = pk5Var8;
                if (objO5 == pk5Var9) {
                }
                pk5 pk5Var11111 = pk5Var9;
                jy9Var.y(apyVar111111112, null, (Function0) objO5, o7lVarE111111112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                o7l o7lVarE111111113 = phw.e(l7lVar, 1.0f);
                apy apyVar111111113 = new apy("Print park summaries for a yosemite trail");
                if (i4 == 4) {
                }
                objO6 = wceVar.o0();
                if (z7) {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                } else {
                    function3 = function1;
                    objO6 = new hxn(function3, HttpConstants.CR);
                    wceVar.R0(objO6);
                }
                jy9Var.y(apyVar111111113, null, (Function0) objO6, o7lVarE111111113, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            } else {
                pk5Var9 = pk5Var8;
            }
            objO5 = new hxn(function1, (byte) 12);
            wceVar.R0(objO5);
            pk5 pk5Var11112 = pk5Var9;
            jy9Var.y(apyVar111111112, null, (Function0) objO5, o7lVarE111111112, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            o7l o7lVarE111111114 = phw.e(l7lVar, 1.0f);
            apy apyVar111111114 = new apy("Print park summaries for a yosemite trail");
            if (i4 == 4) {
            }
            objO6 = wceVar.o0();
            if (z7) {
                function3 = function1;
                objO6 = new hxn(function3, HttpConstants.CR);
                wceVar.R0(objO6);
            } else {
                function3 = function1;
                objO6 = new hxn(function3, HttpConstants.CR);
                wceVar.R0(objO6);
            }
            jy9Var.y(apyVar111111114, null, (Function0) objO6, o7lVarE111111114, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
        } else {
            function3 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r5p(function3, function2, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static final void k(final int i, final int i2, rk5 rk5Var, o7l o7lVar, final cpy cpyVar, final Function0 function0, boolean z) {
        boolean z2;
        int i3;
        byte b;
        boolean z3;
        final o7l o7lVar2;
        final boolean z4;
        f6s f6sVarE;
        int i4;
        o7l o7lVar3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-348278504);
        int i5 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i5 |= wceVar.j(function0) ? 32 : 16;
        }
        int i6 = i5 | 384;
        if ((i2 & 8) == 0) {
            z2 = z;
            int i7 = wceVar.i(z2) ? 2048 : 1024;
            i3 = i6 | i7;
            b = 0;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                wceVar.y0();
                if ((i & 1) != 0 || wceVar.R()) {
                    i4 = i2 & 8;
                    o7lVar3 = l7l.b;
                    if (i4 != 0) {
                        z2 = !szr.D(wceVar);
                        i3 &= -7169;
                    }
                } else {
                    wceVar.w0();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    o7lVar3 = o7lVar;
                }
                boolean z5 = z2;
                wceVar.x();
                b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), z5, null, szr.K(178113870, wceVar, new dup(o7lVar3, cpyVar, function0, b)), wceVar, 3072 | ((i3 >> 6) & SyslogConstants.LOG_ALERT), 4);
                o7lVar2 = o7lVar3;
                z4 = z5;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: eup
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        r2j.k(p45.i0(i | 1), i2, (rk5) obj, o7lVar2, cpyVar, function0, z4);
                        return Unit.a;
                    }
                };
            }
        }
        z2 = z;
        i3 = i6 | i7;
        b = 0;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                i4 = i2 & 8;
                o7lVar3 = l7l.b;
                if (i4 != 0) {
                    z2 = !szr.D(wceVar);
                    i3 &= -7169;
                }
            } else {
                i4 = i2 & 8;
                o7lVar3 = l7l.b;
                if (i4 != 0) {
                    z2 = !szr.D(wceVar);
                    i3 &= -7169;
                }
            }
            boolean z6 = z2;
            wceVar.x();
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), z6, null, szr.K(178113870, wceVar, new dup(o7lVar3, cpyVar, function0, b)), wceVar, 3072 | ((i3 >> 6) & SyslogConstants.LOG_ALERT), 4);
            o7lVar2 = o7lVar3;
            z4 = z6;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: eup
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r2j.k(p45.i0(i | 1), i2, (rk5) obj, o7lVar2, cpyVar, function0, z4);
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(rdq rdqVar, o7l o7lVar, rk5 rk5Var, int i) {
        yh6 yh6Var = ofj.g;
        rdqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-315648894);
        int i2 = (wceVar.h(rdqVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l61 l61VarU = szi.U(rdqVar.b, wceVar, 0);
            o7lVar = l7l.b;
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            if (l61VarU == null) {
                wceVar.F0(-1324226462);
                wceVar.w(false);
            } else {
                wceVar.F0(-1324226461);
                oo3.i(l61VarU, null, phw.d(o7lVar, 1.0f), yh6Var, wceVar, 25008);
                wceVar.w(false);
            }
            p45.c(iyi.E(rdqVar.a, wceVar), null, phw.d(o7lVar, 1.0f), null, yh6Var, wceVar, 1573296, 4024);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(rdqVar, o7lVar, i, (byte) 12);
        }
    }

    public static final void m(efr efrVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        cpy cpyVar = efrVar.a;
        gfr gfrVar = efrVar.e;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2100042111);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(efrVar) : wceVar.j(efrVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            float f = efrVar.b;
            mx8 mx8Var = zfx.a;
            long j = j09.d.a(wceVar, 0).a;
            long jC = vz4.c(j, 0.3f);
            bbt bbtVar = f >= 1.0f ? wy8.d : ey8.d;
            if (f >= 1.0f) {
                if (gfrVar != null) {
                    cpyVar = gfrVar.c;
                }
            } else if (f <= 0.0f || f >= 1.0f) {
                if (gfrVar != null) {
                    cpyVar = gfrVar.a;
                }
            } else if (gfrVar != null) {
                cpyVar = gfrVar.b;
            }
            e9g e9gVar = f >= 1.0f ? a9g.b : efrVar.d;
            jy9 jy9Var = jy9.r;
            pup pupVarD = eo1.d(50);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVar, new owt(pupVarD, pupVarD, pupVarD, pupVarD));
            boolean zE = wceVar.e(f) | wceVar.g(j) | wceVar.g(jC);
            cpy cpyVar2 = cpyVar;
            Object objO0 = wceVar.o0();
            if (zE || objO0 == qk5.a) {
                objO0 = new nk4(f, j, jC, (byte) 2);
                wceVar.R0(objO0);
            }
            o7l o7lVarX = yg8.x(o7lVarI, (Function1) objO0);
            zp3 zp3VarA = efrVar.a();
            float f2 = bq3.a;
            long jD = d19.d.d(wceVar);
            long j2 = bbtVar.a(wceVar, 0).a;
            efrVar.a();
            long j3 = b29.d.a(wceVar, 0).a;
            efrVar.a();
            jy9Var.v(cpyVar2, null, function0, zp3VarA, bq3.a(jD, j3, j2, l29.d.a(wceVar, 0).a, wceVar, 0), xp3.MEDIUM, !(f >= 1.0f), o7lVarX, null, false, e9gVar, efrVar.c, 2, 1, wceVar, ((i2 << 3) & 896) | 805503024, 3456, 16640);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) efrVar, (Object) function0, (Object) o7lVar, i, (byte) 19);
        }
    }

    public static final void n(ktt kttVar, boolean z, Function1 function1, boolean z2, ket ketVar, rk5 rk5Var, int i) {
        int i2;
        kttVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1288117881);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(kttVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? wceVar.h(ketVar) : wceVar.j(ketVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            if (kttVar.equals(itt.a)) {
                wceVar.F0(1213300784);
                qri.m(null, wceVar, 0);
                wceVar.w(false);
            } else {
                if (!(kttVar instanceof jtt)) {
                    throw yjx.p(wceVar, -930694087, false);
                }
                wceVar.F0(1213396419);
                tfg tfgVar = ((jtt) kttVar).a;
                pjt pjtVar = pjt.EditViaTrailDetails;
                int i3 = ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 384;
                int i4 = i2 << 6;
                q2j.s(tfgVar, function1, pjtVar, z, null, z2, ketVar, wceVar, i3 | (i4 & 7168) | (458752 & i4) | (i4 & 3670016));
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(kttVar, z, function1, z2, ketVar, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(h5z h5zVar, rk5 rk5Var, int i) {
        h5z h5zVar2;
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-711118256);
        int i2 = i | (wceVar.j(h5zVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(h5zVar.j, wceVar, 0);
            l7l l7lVar = l7l.b;
            o7l o7lVarY = o41.Y(phw.d(l7lVar, 1.0f));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarY, py8.d.d(wceVar), bb20.k);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            o7l o7lVarV = phw.v(phw.e(l7lVar, 1.0f), 3);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarV);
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
            jy9 jy9Var = jy9.r;
            o7l o7lVarV2 = phw.v(phw.e(ut3.F0(l7lVar, y29.G), 1.0f), 3);
            apy apyVar = new apy("Clear All Tooltip Preferences");
            int i3 = i2 & 14;
            boolean z = i3 == 4 || wceVar.j(h5zVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                b = 0;
                objO0 = new b5z(h5zVar, b);
                wceVar.R0(objO0);
            } else {
                b = 0;
            }
            byte b2 = b;
            jy9Var.E(apyVar, null, (Function0) objO0, o7lVarV2, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
            wceVar.w(true);
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            h5zVar2 = h5zVar;
            boolean z2 = (wceVar.h(uhlVarD0) ? 1 : 0) | ((i3 == 4 || wceVar.j(h5zVar2)) ? (byte) 1 : b2);
            Object objO1 = wceVar.o0();
            if (z2 != 0 || objO1 == pk5Var) {
                objO1 = new mdw((Object) uhlVarD0, (Object) h5zVar2, (byte) 22);
                wceVar.R0(objO1);
            }
            p45.d(null, null, null, j42Var, null, null, false, null, (Function1) objO1, wceVar, 0, 495);
            wceVar.w(true);
        } else {
            h5zVar2 = h5zVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(h5zVar2, i, (byte) 23);
        }
    }

    public static final void p(final tfg tfgVar, final boolean z, final Function0 function0, final Function2 function2, final b9f b9fVar, final Function1 function1, Function2 function3, Function1 function4, Function0 function5, boolean z2, rk5 rk5Var, final int i, final int i2) {
        int i3;
        Function1 function6;
        Function2 function7;
        Function1 function8;
        int i4;
        int i5;
        wce wceVar;
        final Function0 function9;
        final Function1 function10;
        final Function2 function11;
        final boolean z3;
        byte b;
        function0.getClass();
        function2.getClass();
        b9fVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(516185399);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(tfgVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (i & 32768) == 0 ? wceVar2.h(b9fVar) : wceVar2.j(b9fVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function6 = function1;
            i3 |= wceVar2.j(function6) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function6 = function1;
        }
        int i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
            function7 = function3;
        } else {
            function7 = function3;
            if ((i & 1572864) == 0) {
                i3 |= wceVar2.j(function7) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
        }
        int i7 = i2 & 128;
        if (i7 != 0) {
            i3 |= 12582912;
            function8 = function4;
        } else {
            function8 = function4;
            if ((i & 12582912) == 0) {
                i3 |= wceVar2.j(function8) ? 8388608 : 4194304;
            }
        }
        int i8 = i2 & 256;
        if (i8 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i3 |= wceVar2.j(function5) ? 67108864 : 33554432;
        }
        int i9 = i2 & 512;
        if (i9 != 0) {
            i5 = i3 | 805306368;
        } else {
            if ((i & 805306368) == 0) {
                i4 = i3 | (wceVar2.i(z2) ? 536870912 : 268435456);
            } else {
                i4 = i3;
            }
            i5 = i4;
        }
        if (wceVar2.t0(i5 & 1, (i5 & 306783379) != 306783378)) {
            function11 = i6 != 0 ? null : function7;
            function10 = i7 != 0 ? null : function8;
            Function0 function12 = i8 != 0 ? null : function5;
            boolean z4 = i9 != 0 ? false : z2;
            byte b2 = 3;
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            pk5 pk5Var = qk5.a;
            if (z4) {
                wceVar2.F0(1696953520);
                boolean zH = wceVar2.h(e1iVarA);
                Object objO0 = wceVar2.o0();
                if (zH || objO0 == pk5Var) {
                    objO0 = new psn(e1iVarA, null, b2);
                    wceVar2.R0(objO0);
                }
                isg.k(wceVar2, tfgVar, (Function2) objO0);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1697040971);
                wceVar2.w(false);
            }
            uhl uhlVarN0 = al6.N0(function12, wceVar2);
            Unit unit = Unit.a;
            boolean zH2 = wceVar2.h(e1iVarA) | wceVar2.h(uhlVarN0);
            Object objO1 = wceVar2.o0();
            if (zH2 || objO1 == pk5Var) {
                b = 0;
                objO1 = new j6v(e1iVarA, uhlVarN0, null, b);
                wceVar2.R0(objO1);
            } else {
                b = 0;
            }
            isg.k(wceVar2, unit, (Function2) objO1);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            int i10 = ((i5 & 896) == 256 ? (byte) 1 : b) | ((i5 & 14) == 4 ? (byte) 1 : b) | ((i5 & SyslogConstants.LOG_ALERT) == 32 ? (byte) 1 : b) | ((i5 & 7168) == 2048 ? (byte) 1 : b) | (((57344 & i5) == 16384 || ((i5 & 32768) != 0 && wceVar2.j(b9fVar))) ? (byte) 1 : b) | ((458752 & i5) == 131072 ? (byte) 1 : b) | ((3670016 & i5) == 1048576 ? (byte) 1 : b) | ((i5 & 29360128) != 8388608 ? b : (byte) 1);
            Object objO2 = wceVar2.o0();
            if (i10 != 0 || objO2 == pk5Var) {
                tli tliVar = new tli(tfgVar, function0, z, function2, b9fVar, function6, function11, function10);
                wceVar2.R0(tliVar);
                objO2 = tliVar;
            }
            wceVar = wceVar2;
            p45.d(o7lVarD, e1iVarA, null, null, null, null, false, null, (Function1) objO2, wceVar, 6, 508);
            function9 = function12;
            z3 = z4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function9 = function5;
            function10 = function8;
            function11 = function7;
            z3 = z2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: i6v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r2j.p(tfgVar, z, function0, function2, b9fVar, function1, function11, function10, function9, z3, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void q(final h0p h0pVar, o7l o7lVar, final float f, int i, final gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        h0pVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1731008778);
        int i4 = i2 | (wceVar.h(h0pVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.e(f) ? 256 : 128) | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            float f2 = y29.E;
            float f3 = y29.G;
            float f4 = f2 + f3;
            o7l o7lVarH0 = ut3.H0(o7lVar, 0.0f, f3, 1);
            ia3 ia3Var = jy9.p;
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(f3, true, new b31((byte) 25)), ia3Var, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i5 = i4 & 14;
            ln1.c(h0pVar, new uvh(1.0f, true), ut3.M(2, f4 + f2, 0.0f), null, 2, 0.0f, null, null, false, null, null, null, null, szr.K(-510685729, wceVar, new a4e() { // from class: jyv
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Integer num = (Integer) obj2;
                    int iIntValue = num.intValue();
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((wzo) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                    }
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        o7l o7lVarH1 = ut3.H0(jq6.n(f, phw.e(l7l.b, 1.0f), false), y29.C, 0.0f, 2);
                        o7lVarH1.getClass();
                        h0p h0pVar2 = h0pVar;
                        h0pVar2.getClass();
                        o7l o7lVarI = hzg.i(ln1.Z(o7lVarH1, new l0p(h0pVar2, iIntValue, (byte) 4)), pwt.b(y29.n));
                        mok mokVarC = rj3.c(jy9.g, false);
                        int iHashCode2 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP2 = wceVar2.p();
                        o7l o7lVarF2 = e78.F(wceVar2, o7lVarI);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar2);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, mokVarC, ik5.g);
                        h7z.f(wceVar2, q2qVarP2, ik5.f);
                        h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar2, ik5.k);
                        h7z.f(wceVar2, o7lVarF2, ik5.d);
                        gh5Var.invoke(fk3.a, num, wceVar2, Integer.valueOf((iIntValue2 & SyslogConstants.LOG_ALERT) | 6));
                        wceVar2.w(true);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, i5 | 24576, 24576, 16360);
            ofj.v.k(h0pVar, phw.w(l7l.b, 3), h0pVar.m(), null, gzo.a, 0.0f, 0.0f, wceVar, i5 | 24624, SyslogConstants.LOG_AUDIT);
            wceVar.w(true);
            i3 = 2;
        } else {
            wceVar.w0();
            i3 = i;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee8(h0pVar, o7lVar, f, i3, gh5Var, i2);
        }
    }

    public static final void r(frx frxVar, e1i e1iVar, brx brxVar, onu onuVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar;
        frxVar.getClass();
        brxVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(288519786);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(frxVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(e1iVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(brxVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar2.h(onuVar) : wceVar2.j(onuVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 16384 : 8192;
        } else {
            o7lVar2 = o7lVar;
        }
        boolean z = false;
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            zfx.b.getClass();
            cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, y29.G, 7);
            boolean z2 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            if ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && wceVar2.j(onuVar))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new qks(frxVar, brxVar, onuVar, (byte) 21);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            p45.d(o7lVar2, e1iVar, csoVarN, null, null, null, false, null, (Function1) objO0, wceVar, ((i2 >> 12) & 14) | (i2 & SyslogConstants.LOG_ALERT), 504);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) frxVar, (Object) e1iVar, (Object) brxVar, (Object) onuVar, (Object) o7lVar, i, (byte) 11);
        }
    }

    public static final void s(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1574389396);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
            zfx.b.getClass();
            idu iduVarA2 = hdu.a(new j42(y29.E, true, new b31((byte) 25)), ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            jy9Var.F(phw.n(l7lVar, y29.G), y29.l, false, wceVar, 0, 4);
            float f = y29.D;
            jy9Var.F(phw.o(l7lVar, 105.0f, f), 2.0f, false, wceVar, 48, 4);
            wceVar.w(true);
            jy9Var.F(phw.o(l7lVar, 61.0f, f), 2.0f, false, wceVar, 48, 4);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 6);
        }
    }

    public static final void t(ogy ogyVar, Function0 function0, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        Function1 function2;
        l7l l7lVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        qa0 qa0Var;
        wa1 wa1Var3;
        vuh vuhVar;
        wa1 wa1Var4;
        jy9 jy9Var;
        boolean z;
        int i2;
        jy9 jy9Var2 = jy9.G;
        ogyVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1442856081);
        int i3 = i | (wceVar.h(ogyVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var8);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar2, 1.0f);
            ja3 ja3Var = jy9.m;
            ofj ofjVar = al6.h;
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var5);
            h7z.f(wceVar, q2qVarP2, wa1Var6);
            u.A(iHashCode2, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF2, wa1Var8);
            if (ogyVar.a.b.length() == 0) {
                wceVar.F0(-60230340);
                o7l o7lVarE3 = phw.e(l7lVar2, 1.0f);
                idu iduVarA2 = hdu.a(ofjVar, ja3Var, wceVar, 54);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE3);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, wa1Var5);
                h7z.f(wceVar, q2qVarP3, wa1Var6);
                u.A(iHashCode3, wceVar, wa1Var7, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF3, wa1Var8);
                bx9 bx9Var = biw.a;
                qa0Var = qa0Var2;
                wa1Var2 = wa1Var6;
                jy9Var2.F(phw.o(l7lVar2, 61.0f, y29.D), 2.0f, false, wceVar, 48, 4);
                vlf vlfVar = vlf.j;
                mx8 mx8Var = mx8.a;
                wa1Var = wa1Var8;
                jy9Var = jy9Var2;
                l7lVar = l7lVar2;
                z = true;
                wa1Var3 = wa1Var7;
                vuhVar = vuhVar2;
                wa1Var4 = wa1Var5;
                vlfVar.r(bx8.D, "Close", "Close terrain sheet", null, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 21) & 234881024) | 197040, 216);
                wceVar = wceVar;
                wceVar.w(true);
                i2 = 0;
                wceVar.w(false);
                function2 = function1;
            } else {
                l7lVar = l7lVar2;
                wa1Var = wa1Var8;
                wa1Var2 = wa1Var6;
                qa0Var = qa0Var2;
                wa1Var3 = wa1Var7;
                vuhVar = vuhVar2;
                wa1Var4 = wa1Var5;
                jy9Var = jy9Var2;
                z = true;
                wceVar.F0(-59345445);
                rvp rvpVar = ogyVar.a;
                int i4 = i3 & 896;
                boolean z2 = i4 == 256;
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (z2 || objO0 == pk5Var) {
                    function2 = function1;
                    objO0 = new lp5(function2, (byte) 7);
                    wceVar.R0(objO0);
                } else {
                    function2 = function1;
                }
                Function1 function3 = (Function1) objO0;
                boolean z3 = i4 == 256;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new vlx(function2, (byte) 11);
                    wceVar.R0(objO1);
                }
                Function0 function4 = (Function0) objO1;
                boolean z4 = i4 == 256;
                Object objO2 = wceVar.o0();
                if (z4 || objO2 == pk5Var) {
                    objO2 = new vlx(function2, (byte) 12);
                    wceVar.R0(objO2);
                }
                rvp rvpVar2 = rvp.d;
                q2j.e(rvpVar, function0, function3, function4, (Function0) objO2, null, wceVar, i3 & SyslogConstants.LOG_ALERT);
                wceVar = wceVar;
                i2 = 0;
                wceVar.w(false);
            }
            wceVar.w(z);
            x05 x05VarA2 = v05.a(new j42(y29.C, z, new b31((byte) 25)), ia3Var, wceVar, i2);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var4);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var);
            bx9 bx9Var2 = biw.a;
            boolean z5 = z;
            jy9 jy9Var3 = jy9Var;
            jy9Var3.F(phw.o(l7lVar, 207.0f, 36.0f), y29.l, false, wceVar, 6, 4);
            jy9Var3.F(phw.o(l7lVar, 170.0f, 12.0f), 2.0f, false, wceVar, 54, 4);
            wceVar.w(z5);
            wceVar.w(z5);
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ahy(ogyVar, function0, function2, o7lVar, i);
        }
    }

    public static final void u(c5w c5wVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        q8x q8xVar;
        c5wVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(411438064);
        int i4 = i | (wceVar.h(c5wVar) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar.h(o7lVar2) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVar4 = i5 != 0 ? l7l.b : o7lVar2;
            boolean zBooleanValue = ((Boolean) wceVar.n(b39.g)).booleanValue();
            if (zBooleanValue) {
                mx8 mx8Var = zfx.a;
                q8xVar = new q8x(my8.d, m29.d);
            } else if (zBooleanValue) {
                k530.a();
                return;
            } else {
                mx8 mx8Var2 = zfx.a;
                q8xVar = new q8x(yx8.d, l29.d);
            }
            y8x.a.a(c5wVar.a, q8xVar, o7lVar4, j8x.Strong, m8x.Sm, null, false, wceVar, ((i3 << 3) & 896) | 27648, 224);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 28, i, i2, c5wVar, o7lVar3);
        }
    }

    public static final void v(Function2 function2, Function0 function0, rk5 rk5Var, int i) {
        Function0 function1;
        function2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(378786702);
        int i2 = (wceVar.j(function2) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            function1 = function0;
            dl5.j(function1, null, szr.K(671574565, wceVar, new af20(function2, function0)), wceVar, ((i2 >> 3) & 14) | 384, 2);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new af20(function2, function1, i, b);
        }
    }

    public static final void w(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1467027011);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l7l.b) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(1427531752, wceVar, new ih10((byte) 14)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, (byte) 17);
        }
    }

    public static final void x(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-942208655);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l7l.b) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(227282524, wceVar, new ih10(HttpConstants.CR)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, (byte) 16);
        }
    }

    public static final void y(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1040534580);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(533593601, wceVar, new pcv(o7lVar, function0)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function0, o7lVar, i, (byte) 10);
        }
    }

    public static final void z(vei veiVar, boolean z, float f, float f2, float f3, q000 q000Var) {
        q000Var.getClass();
        vei veiVarB = a.b();
        if (z) {
            veiVarB.add(l000.a);
        }
        veiVarB.add(q000Var);
        veiVar.add(new r000(isg.c0(a.a(veiVarB)), f, f2, f3));
    }
}
