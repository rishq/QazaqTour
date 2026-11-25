package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.hardware.camera2.CameraCharacteristics;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.zip.GZIPInputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class iym {
    public static volatile hym a;
    public static final gh5 b = new gh5(false, 1316636233, new kh5(0));
    public static final gh5 c = new gh5(false, -791381969, new kh5(1));
    public static final gh5 d = new gh5(false, 743658067, new kh5(2));
    public static final gh5 e = new gh5(false, -608203843, new kh5(12));
    public static final gh5 f = new gh5(false, 830789831, new kh5(HttpConstants.CR));
    public static final gh5 g = new gh5(false, 1465922444, new rh5(29));
    public static final gh5 h = new gh5(false, 573940960, new gi5(3));
    public static final gh5 i = new gh5(false, -1411534259, new ji5((byte) 10));
    public static final gh5 j = new gh5(false, 859494274, new ji5((byte) 11));
    public static final gh5 k = new gh5(false, -1663315542, new li5(18));
    public static final int[] l = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97};
    public static final jp9 m = new jp9();
    public static final i650 n = new i650(5);

    public static final ArrayList B(xjh xjhVar) {
        return uwm.y(xjhVar).a;
    }

    public static final ArrayList C(kkh kkhVar) {
        gkh gkhVar = sch.b;
        gkhVar.getClass();
        return ((sch) u8o.N(kkhVar.d, gkhVar)).a;
    }

    public static y9a D() {
        return y9a.b;
    }

    public static ArrayList E(oy3 oy3Var, t44 t44Var, ArrayList arrayList) throws InitializationException {
        String strT;
        try {
            ArrayList arrayList2 = new ArrayList();
            if (t44Var == null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add((String) it.next());
                }
            } else {
                try {
                    strT = t(oy3Var.e, t44Var.b(), arrayList);
                } catch (IllegalStateException unused) {
                    strT = null;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!str.equals(strT)) {
                        arrayList3.add(oy3Var.d(str));
                    }
                }
                Iterator it3 = t44Var.a(arrayList3).iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((i34) it3.next()).c());
                }
            }
            return arrayList2;
        } catch (CameraAccessExceptionCompat e2) {
            throw new InitializationException(new CameraUnavailableException(e2));
        } catch (CameraUnavailableException e3) {
            throw new InitializationException(e3);
        }
    }

    public static final och F(bkh bkhVar) {
        bkhVar.getClass();
        gkh gkhVar = xbh.b;
        gkhVar.getClass();
        return ((xbh) u8o.N(bkhVar.f, gkhVar)).a;
    }

    public static final och G(ikh ikhVar) {
        ikhVar.getClass();
        gkh gkhVar = dch.b;
        gkhVar.getClass();
        return ((dch) u8o.N(ikhVar.l, gkhVar)).a;
    }

    public static final p3h I(q3h q3hVar) {
        q3hVar.getClass();
        return new p3h(q3hVar.getSectionType(), q3hVar.getSectionIndex(), q3hVar.getDetailedSectionType(), q3hVar.getItemType(), q3hVar.getItemSlug(), q3hVar.getItemIndex());
    }

    public static final Pair J(GZIPInputStream gZIPInputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, gZIPInputStream.available()));
            jq6.u(gZIPInputStream, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            int length = byteArray.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                if (byteArray[i2] == 10) {
                    break;
                }
                i2++;
            }
            IntRange intRangeL = ixr.l(0, i2);
            intRangeL.getClass();
            String str = new String(intRangeL.isEmpty() ? new byte[0] : t52.j(byteArray, intRangeL.b, intRangeL.c + 1), Charsets.UTF_8);
            IntRange intRangeL2 = ixr.l(i2 + 1, byteArray.length);
            intRangeL2.getClass();
            Pair pair = new Pair(intRangeL2.isEmpty() ? new byte[0] : t52.j(byteArray, intRangeL2.b, intRangeL2.c + 1), str);
            gZIPInputStream.close();
            return pair;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(gZIPInputStream, th);
                throw th2;
            }
        }
    }

    public static final void K(nfh nfhVar) {
        m6d.q.getClass();
        wra entries = duk.getEntries();
        wra entries2 = duk.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries2));
        Iterator<E> it = entries2.iterator();
        while (it.hasNext()) {
            arrayList.add(((duk) it.next()).getFlag$org_jetbrains_kotlin_kotlin_metadata());
        }
        entries.getClass();
    }

    public static final gw7 L(nfh nfhVar) {
        k6d k6dVar = m6d.e;
        k6dVar.getClass();
        wra entries = h6l.getEntries();
        wra entries2 = h6l.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries2));
        Iterator<E> it = entries2.iterator();
        while (it.hasNext()) {
            arrayList.add(((h6l) it.next()).getFlag$org_jetbrains_kotlin_kotlin_metadata());
        }
        return new gw7(nfhVar, k6dVar, entries, arrayList);
    }

    public static final long M(long j2) {
        return j2 < 95617584000000L ? j2 : j2 / 1000000;
    }

    public static final ArrayList N(List list, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(mt.c);
        }
        arrayList.addAll(list);
        int i2 = list.isEmpty() ? 4 : 0;
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(pt.c);
        }
        return arrayList;
    }

    public static final void O(nfh nfhVar, l6d l6dVar) {
        l6dVar.getClass();
        wra entries = kdt.getEntries();
        wra entries2 = kdt.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries2));
        Iterator<E> it = entries2.iterator();
        while (it.hasNext()) {
            arrayList.add(new c6d(l6dVar, ((kdt) it.next()).ordinal()));
        }
        entries.getClass();
    }

    public static final u8v P(x8v x8vVar) {
        x8vVar.getClass();
        Long l2 = x8vVar.e;
        if (l2 != null) {
            return new r8v(x8vVar.a, x8vVar.b, x8vVar.c, x8vVar.d, l2);
        }
        String str = x8vVar.f;
        String str2 = x8vVar.a;
        Long l3 = x8vVar.b;
        return str != null ? new s8v(str2, l3, x8vVar.c, x8vVar.d, str) : new t8v(str2, l3, x8vVar.c, x8vVar.d);
    }

    public static final void Q(View view, float f2) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        layoutParams.height = (int) f2;
        view.setLayoutParams(layoutParams);
    }

    public static final o7l R(boolean z, boolean z2, Function0 function0) {
        o7l dgxVar = l7l.b;
        if (!z || !cgx.a) {
            return dgxVar;
        }
        if (z2) {
            dgxVar = new dgx(m);
        }
        return dgxVar.d(new agx(function0));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final xu5 S(mr10 mr10Var, Context context, final int i2, View view, final mu5 mu5Var, mr5 mr5Var) {
        final hr10 hr10Var;
        hr10 hr10VarW;
        hr10 hr10VarZ;
        x0 i06Var;
        x0 x0Var;
        x73 x73Var;
        x73 u16Var;
        String str;
        Object next;
        context.getClass();
        view.getClass();
        mu5Var.getClass();
        final lr10 lr10Var = mr10Var instanceof lr10 ? (lr10) mr10Var : null;
        if (lr10Var != null) {
            Iterator it = lr10Var.d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((hr10) next).b != gr10.Accept);
            hr10VarW = (hr10) next;
            if (hr10VarW != null) {
                hr10Var = hr10VarW;
            } else if (lr10Var != null) {
                hr10VarW = a3j.w(lr10Var);
                hr10Var = hr10VarW;
            } else {
                hr10Var = null;
            }
        } else if (lr10Var != null) {
            hr10VarW = a3j.w(lr10Var);
            hr10Var = hr10VarW;
        } else {
            hr10Var = null;
        }
        if (lr10Var == null || (hr10VarZ = a3j.y(lr10Var)) == null) {
            hr10VarZ = lr10Var != null ? a3j.z(lr10Var) : null;
        }
        if (lr10Var == null) {
            return xu5.l;
        }
        gr10 gr10Var = hr10Var != null ? hr10Var.b : null;
        switch (gr10Var == null ? -1 : k06.b[gr10Var.ordinal()]) {
            case 1:
                String string = context.getString(R.string.accept);
                string.getClass();
                i06Var = new i06(string);
                x0Var = i06Var;
                break;
            case 2:
                String string2 = context.getString(R.string.follow_member);
                string2.getClass();
                i06Var = new i06(string2);
                x0Var = i06Var;
                break;
            case 3:
                String string3 = context.getString(R.string.requested);
                i06Var = new j06(string3, sh5.p(context, R.string.unfollow, string3));
                x0Var = i06Var;
                break;
            case 4:
                String string4 = context.getString(R.string.following);
                i06Var = new j06(string4, sh5.p(context, R.string.unfollow, string4));
                x0Var = i06Var;
                break;
            case 5:
                String string5 = context.getString(R.string.blocked);
                i06Var = new h06(string5, sh5.p(context, R.string.unblock, string5));
                x0Var = i06Var;
                break;
            case 6:
                String string6 = context.getString(R.string.block_member);
                i06Var = new h06(string6, sh5.p(context, R.string.block_member, string6));
                x0Var = i06Var;
                break;
            default:
                x0Var = g06.d;
                break;
        }
        Object[] objArr = 0;
        if (!(x0Var instanceof g06) && !(x0Var instanceof i06)) {
            boolean z = x0Var instanceof h06;
            if (!z && !(x0Var instanceof j06)) {
                k530.a();
                return null;
            }
            h06 h06Var = z ? (h06) x0Var : null;
            if (h06Var == null || (str = h06Var.e) == null) {
                j06 j06Var = x0Var instanceof j06 ? (j06) x0Var : null;
                str = j06Var != null ? j06Var.e : "";
            }
            String str2 = str;
            if (hr10Var != null) {
                lr10 lr10Var2 = lr10Var;
                lr10Var = lr10Var2;
                u16Var = new u16(new t16(i2, view, lr10Var2, hr10Var, str2, mu5Var), objArr == true ? 1 : 0);
            } else {
                x73Var = ss4.e;
            }
            final byte b2 = 1;
            final hr10 hr10Var2 = hr10VarZ;
            x73 x73Var2 = new x73() { // from class: lu5
                @Override // defpackage.x73
                public final void onClick(View view2) {
                    byte b3 = b2;
                    lr10 lr10Var3 = lr10Var;
                    int i3 = i2;
                    mu5 mu5Var2 = mu5Var;
                    hr10 hr10Var3 = hr10Var2;
                    switch (b3) {
                        case 0:
                            view2.getClass();
                            if (hr10Var3 != null) {
                                mu5Var2.U2(new v8n(i3, lr10Var3), hr10Var3);
                            }
                            break;
                        default:
                            view2.getClass();
                            if (hr10Var3 != null) {
                                mu5Var2.U2(new v8n(i3, lr10Var3), hr10Var3);
                            }
                            break;
                    }
                }
            };
            boolean z2 = lr10Var.f;
            boolean z3 = !z2;
            Integer num = (Integer) x0Var.c;
            return new xu5(x0Var, z2, z3, u16Var, num != null ? num.intValue() : 0, x73Var2);
        }
        final byte b3 = 0;
        x73Var = new x73() { // from class: lu5
            @Override // defpackage.x73
            public final void onClick(View view2) {
                byte b4 = b3;
                lr10 lr10Var3 = lr10Var;
                int i3 = i2;
                mu5 mu5Var2 = mu5Var;
                hr10 hr10Var3 = hr10Var;
                switch (b4) {
                    case 0:
                        view2.getClass();
                        if (hr10Var3 != null) {
                            mu5Var2.U2(new v8n(i3, lr10Var3), hr10Var3);
                        }
                        break;
                    default:
                        view2.getClass();
                        if (hr10Var3 != null) {
                            mu5Var2.U2(new v8n(i3, lr10Var3), hr10Var3);
                        }
                        break;
                }
            }
        };
        u16Var = x73Var;
        final byte b4 = 1;
        final hr10 hr10Var3 = hr10VarZ;
        x73 x73Var3 = new x73() { // from class: lu5
            @Override // defpackage.x73
            public final void onClick(View view2) {
                byte b5 = b4;
                lr10 lr10Var3 = lr10Var;
                int i3 = i2;
                mu5 mu5Var2 = mu5Var;
                hr10 hr10Var4 = hr10Var3;
                switch (b5) {
                    case 0:
                        view2.getClass();
                        if (hr10Var4 != null) {
                            mu5Var2.U2(new v8n(i3, lr10Var3), hr10Var4);
                        }
                        break;
                    default:
                        view2.getClass();
                        if (hr10Var4 != null) {
                            mu5Var2.U2(new v8n(i3, lr10Var3), hr10Var4);
                        }
                        break;
                }
            }
        };
        boolean z4 = lr10Var.f;
        boolean z5 = !z4;
        Integer num2 = (Integer) x0Var.c;
        return new xu5(x0Var, z4, z5, u16Var, num2 != null ? num2.intValue() : 0, x73Var3);
    }

    public static String T(qt8 qt8Var) {
        return String.format(Locale.getDefault(), "%.1f˚", Arrays.copyOf(new Object[]{Double.valueOf(qt8Var.a)}, 1));
    }

    public static final gw7 U(nfh nfhVar) {
        k6d k6dVar = m6d.d;
        k6dVar.getClass();
        wra entries = ep20.getEntries();
        wra entries2 = ep20.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries2));
        Iterator<E> it = entries2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ep20) it.next()).getFlag$org_jetbrains_kotlin_kotlin_metadata());
        }
        return new gw7(nfhVar, k6dVar, entries, arrayList);
    }

    public static final void a(uyb uybVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-300254043);
        int i3 = i2 | (wceVar.j(uybVar) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            cpy cpyVar = uybVar.c;
            riy riyVar = riy.Size400;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.G;
            vlfVar.y(cpyVar, ut3.J0(o7lVarE, 0.0f, f2, 0.0f, 0.0f, 13), new uhy(3), null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1000);
            vlfVar.I(uybVar.d, ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, f2, 5), new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1000);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new syb(uybVar, i2, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void b(final long j2, final pyb pybVar, final boolean z, rk5 rk5Var, final int i2) {
        l7l l7lVar;
        pk5 pk5Var;
        float f2;
        boolean z2;
        jy9 jy9Var = jy9.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(665163630);
        int i3 = i2 | (wceVar.g(j2) ? 4 : 2) | (wceVar.h(pybVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar2 = l7l.b;
            pk5 pk5Var2 = qk5.a;
            if (z) {
                cpy cpyVarH = yjx.h(-1089192201, R.string.parks_passport_download_park_cta, wceVar);
                int i4 = i3 & SyslogConstants.LOG_ALERT;
                boolean z3 = i4 == 32;
                Object objO0 = wceVar.o0();
                if (z3 || objO0 == pk5Var2) {
                    l7lVar = l7lVar2;
                    pk5Var = pk5Var2;
                    f2 = 1.0f;
                    ijb ijbVar = new ijb(0, pybVar, pyb.class, "onDownloadParkClick", "onDownloadParkClick()V", 0, (byte) 18);
                    wceVar.R0(ijbVar);
                    objO0 = ijbVar;
                } else {
                    pk5Var = pk5Var2;
                    f2 = 1.0f;
                    l7lVar = l7lVar2;
                }
                cpy bpyVar = new bpy(R.string.parks_passport_download_park_cta);
                mx8 mx8Var = mx8.a;
                jy9Var.E(cpyVarH, bpyVar, (Function0) ((dfh) objO0), ut3.J0(phw.e(l7lVar, f2), 0.0f, y29.E, 0.0f, 0.0f, 13), null, false, false, null, dx8.r, 0, 0, wceVar, 0, 3824);
                cpy bpyVar2 = new bpy(R.string.parks_passport_explore_park_cta);
                cpy bpyVar3 = new bpy(R.string.parks_passport_explore_park_cta);
                o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, f2), 0.0f, y29.C, 1);
                boolean z4 = (i4 == 32) | ((i3 & 14) == 4);
                Object objO1 = wceVar.o0();
                if (z4 || objO1 == pk5Var) {
                    z2 = false;
                    objO1 = new qyb(pybVar, j2, 0 == true ? 1 : 0);
                    wceVar.R0(objO1);
                } else {
                    z2 = false;
                }
                jy9Var.B(bpyVar2, bpyVar3, (Function0) objO1, o7lVarH0, null, false, false, null, 0, 0, wceVar, 0, 4080);
                wceVar = wceVar;
                wceVar.w(z2);
            } else {
                cpy cpyVarH2 = yjx.h(-1088282196, R.string.parks_passport_explore_park_cta, wceVar);
                cpy bpyVar4 = new bpy(R.string.parks_passport_explore_park_cta);
                o7l o7lVarH1 = ut3.H0(phw.e(l7lVar2, 1.0f), 0.0f, y29.C, 1);
                boolean z5 = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                Object objO2 = wceVar.o0();
                if (z5 || objO2 == pk5Var2) {
                    objO2 = new qyb(pybVar, j2, b2);
                    wceVar.R0(objO2);
                }
                jy9Var.E(cpyVarH2, bpyVar4, (Function0) objO2, o7lVarH1, null, false, false, null, null, 0, 0, wceVar, 0, 4080);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(j2, pybVar, z, i2) { // from class: ryb
                public final /* synthetic */ long b;
                public final /* synthetic */ pyb c;
                public final /* synthetic */ boolean d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    iym.b(this.b, this.c, this.d, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(long j2, pyb pybVar, uyb uybVar, rk5 rk5Var, int i2) {
        wce wceVar;
        pyb pybVar2 = pybVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(940070703);
        byte b2 = 2;
        int i3 = i2 | (wceVar2.g(j2) ? 4 : 2) | (wceVar2.h(pybVar2) ? 32 : 16) | (wceVar2.j(uybVar) ? 256 : 128);
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.parks_passport_explore_park_cta);
            bpy bpyVar2 = new bpy(R.string.parks_passport_explore_park_cta);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.C;
            o7l o7lVarH0 = ut3.H0(o7lVarE, 0.0f, f2, 1);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new qyb(pybVar2, j2, b2);
                wceVar2.R0(objO0);
            }
            jy9Var.E(bpyVar, bpyVar2, (Function0) objO0, o7lVarH0, null, false, false, null, null, 0, 0, wceVar2, 0, 4080);
            bpy bpyVar3 = new bpy(R.string.parks_passport_collect_park_stamp_cta);
            bpy bpyVar4 = new bpy(R.string.parks_passport_collect_park_stamp_cta);
            boolean z2 = uybVar.g;
            o7l o7lVarH1 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, f2, 1);
            boolean z3 = (i4 == 32) | (i5 == 4);
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                pybVar2 = pybVar;
                objO1 = new qyb(pybVar2, j2, (byte) 3);
                wceVar2.R0(objO1);
            } else {
                pybVar2 = pybVar;
            }
            wceVar = wceVar2;
            jy9Var.B(bpyVar3, bpyVar4, (Function0) objO1, o7lVarH1, null, false, z2, null, 0, 0, wceVar, 0, 4016);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tyb(j2, pybVar2, uybVar, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    /* JADX WARN: Code duplicated, block: B:51:0x015c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0191  */
    /* JADX WARN: Code duplicated, block: B:56:0x0195  */
    /* JADX WARN: Code duplicated, block: B:58:0x019a  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac  */
    public static final void d(long j2, pyb pybVar, uyb uybVar, rk5 rk5Var, int i2) {
        pk5 pk5Var;
        ufx ufxVar;
        boolean z;
        boolean z2;
        Object objO0;
        pyb pybVar2 = pybVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(773114555);
        byte b2 = 4;
        int i3 = i2 | (wceVar.g(j2) ? 4 : 2) | (wceVar.h(pybVar2) ? 32 : 16) | (wceVar.j(uybVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.parks_passport_share_park_stamp_cta);
            bpy bpyVar2 = new bpy(R.string.parks_passport_share_park_stamp_cta);
            w8g w8gVar = new w8g(R.drawable.ic_share);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, f2, 0.0f, 0.0f, 13);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            int i5 = i3 & 14;
            boolean z3 = (i4 == 32) | (i5 == 4);
            Object objO1 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO1 == pk5Var2) {
                objO1 = new qyb(pybVar2, j2, b2);
                wceVar.R0(objO1);
            }
            jy9Var.E(bpyVar, bpyVar2, (Function0) objO1, o7lVarJ0, null, false, false, null, w8gVar, 0, 0, wceVar, 0, 3824);
            bpy bpyVar3 = new bpy(R.string.parks_passport_explore_park_cta);
            bpy bpyVar4 = new bpy(R.string.parks_passport_explore_park_cta);
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, f2, 1);
            boolean z4 = (i4 == 32) | (i5 == 4);
            Object objO2 = wceVar.o0();
            if (z4) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO2 == pk5Var) {
                }
                pk5 pk5Var3 = pk5Var;
                jy9Var.y(bpyVar3, bpyVar4, (Function0) objO2, o7lVarH0, null, false, false, null, null, 0, 0, wceVar, 0, 4080);
                bpy bpyVar5 = new bpy(R.string.parks_passport_remove_park_stamp_cta);
                bpy bpyVar6 = new bpy(R.string.parks_passport_remove_park_stamp_cta);
                if (uybVar.g) {
                    mx8 mx8Var = zfx.a;
                    ufxVar = l29.d;
                } else {
                    mx8 mx8Var2 = zfx.a;
                    ufxVar = d29.d;
                }
                zp3 zp3Var = new zp3(ufxVar, c29.d);
                float f3 = bq3.a;
                pl8 pl8VarA = bq3.a(d19.d.d(wceVar), 0L, 0L, 0L, wceVar, 14);
                xp3 xp3Var = xp3.MEDIUM;
                boolean z5 = uybVar.g;
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                if (i4 != 32) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z | (i5 == 4);
                objO0 = wceVar.o0();
                if (!z2 || objO0 == pk5Var3) {
                    pybVar2 = pybVar;
                    objO0 = new qyb(pybVar2, j2, (byte) 6);
                    wceVar.R0(objO0);
                } else {
                    pybVar2 = pybVar;
                }
                jy9Var.v(bpyVar5, bpyVar6, (Function0) objO0, zp3Var, pl8VarA, xp3Var, true, o7lVarE2, null, z5, null, null, 0, 0, wceVar, 14352384, 0, 32000);
                wceVar = wceVar;
            }
            objO2 = new qyb(pybVar2, j2, (byte) 5);
            wceVar.R0(objO2);
            pk5 pk5Var4 = pk5Var;
            jy9Var.y(bpyVar3, bpyVar4, (Function0) objO2, o7lVarH0, null, false, false, null, null, 0, 0, wceVar, 0, 4080);
            bpy bpyVar7 = new bpy(R.string.parks_passport_remove_park_stamp_cta);
            bpy bpyVar8 = new bpy(R.string.parks_passport_remove_park_stamp_cta);
            if (uybVar.g) {
                mx8 mx8Var3 = zfx.a;
                ufxVar = l29.d;
            } else {
                mx8 mx8Var4 = zfx.a;
                ufxVar = d29.d;
            }
            zp3 zp3Var2 = new zp3(ufxVar, c29.d);
            float f4 = bq3.a;
            pl8 pl8VarA2 = bq3.a(d19.d.d(wceVar), 0L, 0L, 0L, wceVar, 14);
            xp3 xp3Var2 = xp3.MEDIUM;
            boolean z6 = uybVar.g;
            o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
            if (i4 != 32) {
                z = false;
            } else {
                z = true;
            }
            z2 = z | (i5 == 4);
            objO0 = wceVar.o0();
            if (z2) {
                pybVar2 = pybVar;
                objO0 = new qyb(pybVar2, j2, (byte) 6);
                wceVar.R0(objO0);
            } else {
                pybVar2 = pybVar;
                objO0 = new qyb(pybVar2, j2, (byte) 6);
                wceVar.R0(objO0);
            }
            jy9Var.v(bpyVar7, bpyVar8, (Function0) objO0, zp3Var2, pl8VarA2, xp3Var2, true, o7lVarE3, null, z6, null, null, 0, 0, wceVar, 14352384, 0, 32000);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tyb(j2, pybVar2, uybVar, i2, (byte) 1);
        }
    }

    public static final void e(d17 d17Var, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i2) {
        Function0 function3 = function0;
        d17Var.getClass();
        function3.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1370061892);
        int i3 = (wceVar.h(d17Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new aj(function3, (byte) 11);
                wceVar.R0(objO0);
            }
            yg8.b(0, 1, wceVar, (Function0) objO0, false);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k);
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
            int i4 = (i3 >> 3) & 14;
            q(function3, wceVar, i4);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int i5 = i3;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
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
            if (d17Var instanceof a17) {
                wceVar.F0(1755829881);
                uwm.h(wceVar, 0);
                wceVar.w(false);
            } else if (d17Var instanceof c17) {
                wceVar.F0(1755832128);
                h(((c17) d17Var).a, function2, wceVar, (i5 >> 6) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else {
                if (d17Var instanceof z07) {
                    wceVar.F0(1755838714);
                    yqk.c(function1, wceVar, (i5 >> 6) & 14);
                    wceVar.w(false);
                } else {
                    if (!(d17Var instanceof b17)) {
                        throw yjx.p(wceVar, 1755828289, false);
                    }
                    wceVar.F0(1755842907);
                    function3 = function0;
                    yqk.g(function3, wceVar, i4);
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(true);
            }
            function3 = function0;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) d17Var, (Object) function3, (Object) function1, (Object) function2, i2, (byte) 1);
        }
    }

    public static final void f(d17 d17Var, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i2) {
        d17Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-387511875);
        byte b2 = 2;
        int i3 = i2 | (wceVar.h(d17Var) ? 4 : 2) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Unit unit = Unit.a;
            int i4 = i3 & 7168;
            boolean z = i4 == 2048;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new hv1(b2, null, function2);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            boolean z2 = (i4 == 2048) | ((i3 & 896) == 256);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new p07(function2, function1, b3);
                wceVar.R0(objO1);
            }
            e(d17Var, (Function0) objO1, function0, function2, wceVar, (i3 & 14) | 384 | i4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) d17Var, function0, (b4e) function1, (Object) function2, i2, (byte) 19);
        }
    }

    public static final void g(f07 f07Var, rk5 rk5Var, int i2) {
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(876281769);
        int i3 = i2 | (wceVar.h(f07Var) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, y29.E, 1);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            u8o.e(f07Var.c, m8g.Large, null, wceVar, 48, 4);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            vlf vlfVar = vlf.u;
            cpy cpyVar = f07Var.a;
            uiy uiyVar = uiy.Size200;
            Boolean bool = Boolean.TRUE;
            float f2 = qbi.b;
            wceVar = wceVar;
            vlfVar.I(cpyVar, null, null, null, uiyVar, 0, 0, null, bool, new tbi(0, f2, 0), wceVar, 100687872, 0, 238);
            apy apyVar = f07Var.b;
            uiy uiyVar2 = uiy.Size150;
            mx8 mx8Var = zfx.a;
            b2 = 0;
            vlfVar.I(apyVar, null, null, o29.d, uiyVar2, 0, 0, null, bool, new tbi(0, f2, 0), wceVar, 100687872, 0, 230);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            b2 = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(f07Var, i2, b2);
        }
    }

    public static final void h(List list, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(420114822);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b2 = 1;
        byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            Unit unit = Unit.a;
            boolean zH = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(e1iVarA);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new u07(function1, e1iVarA, (Continuation) null);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            o7l o7lVarH0 = ut3.H0(phw.d(l7l.b, 1.0f), y29.G, 0.0f, 2);
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).e, wceVar);
            boolean z = (i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar.j(list));
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new w94(list, b2);
                wceVar.R0(objO1);
            }
            p45.d(o7lVarH0, e1iVarA, gogVarJ, null, null, null, false, null, (Function1) objO1, wceVar, 0, 504);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q07(list, function1, i2, b3);
        }
    }

    public static final void i(String str, String str2, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        str.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-600752257);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            qw2 qw2Var = qw2.Large;
            qw2 qw2Var2 = qw2.Medium;
            qw2Var2.getClass();
            o7l o7lVarN = phw.n(l7l.b, qw2Var2.m634getImageSizeD9Ej5fM());
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            mx8 mx8Var = zfx.a;
            cm60.b(new sw2(str), str2, qw2Var, uq50.m(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), qw2Var2.m633getBorderStrokeD9Ej5fM(), py8.d.d(wceVar), owtVar), function0, false, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 384 | ((i3 << 6) & 57344), 32);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j07(str, str2, function0, i2, (byte) 1);
        }
    }

    public static final void j(uyb uybVar, pyb pybVar, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        int i3;
        boolean z2;
        uybVar.getClass();
        pybVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1760054159);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(uybVar) : wceVar.j(uybVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(pybVar) : wceVar.j(pybVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z2 = z;
            i3 |= wceVar.i(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = ((i3 >> 6) & 14) | 1575936;
            int i5 = i3 << 3;
            c5q.e(z2, null, 0.0f, true, function0, function1, szr.K(1627310757, wceVar, new lk7(uybVar, pybVar, (byte) 27)), wceVar, i4 | (57344 & i5) | (i5 & 458752), 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) uybVar, (Object) pybVar, z, (Object) function0, (Object) function1, i2, (byte) 3);
        }
    }

    public static final void k(String str, cpy cpyVar, apy apyVar, cpy cpyVar2, boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(772337060);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(cpyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(apyVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(cpyVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.i(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-879208717, wceVar, new n14(o7lVar, cpyVar2, str, cpyVar, apyVar, function0, z, function1)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o14(str, cpyVar, apyVar, cpyVar2, z, function0, function1, o7lVar, i2);
        }
    }

    public static final void l(b9e b9eVar, Function1 function1, rk5 rk5Var, int i2) {
        Function1 function2;
        wce wceVar;
        pk5 pk5Var;
        int i3;
        b9e b9eVar2 = b9eVar;
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1507567362);
        int i4 = (wceVar2.j(b9eVar2) ? 4 : 2) | i2 | (wceVar2.j(function1) ? 32 : 16);
        if (wceVar2.t0(i4 & 1, (i4 & 19) != 18)) {
            uhl uhlVarD0 = ut3.d0(b9eVar2.i, wceVar2, 0);
            uhl uhlVarD1 = ut3.d0(b9eVar2.k, wceVar2, 0);
            c9e c9eVar = (c9e) uhlVarD0.getValue();
            int i5 = i4 & 14;
            boolean z = i5 == 4 || wceVar2.j(b9eVar2);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                i3 = i5;
                q2e q2eVar = new q2e(0, b9eVar2, b9e.class, "onReportButtonClick", "onReportButtonClick()V", 0, (byte) 3);
                wceVar2.R0(q2eVar);
                objO0 = q2eVar;
            } else {
                i3 = i5;
                pk5Var = pk5Var2;
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            boolean z2 = i3 == 4 || wceVar2.j(b9eVar2);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new q2e(0, b9eVar2, b9e.class, "onExploreTrailButtonClick", "onExploreTrailButtonClick()V", 0, (byte) 4);
                wceVar2.R0(objO1);
            }
            function2 = function1;
            wceVar = wceVar2;
            p(c9eVar, function0, (Function0) ((dfh) objO1), function2, wceVar, (i4 << 6) & 7168);
            if (((Boolean) uhlVarD1.getValue()).booleanValue()) {
                wceVar.F0(-533242818);
                iyi.g(wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-533210144);
                wceVar.w(false);
            }
        } else {
            b9eVar2 = b9eVar2;
            function2 = function1;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(b9eVar2, function2, i2, (byte) 8);
        }
    }

    public static final void m(i1r i1rVar, o7l o7lVar, rk5 rk5Var, int i2) {
        i1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1584510491);
        int i3 = (wceVar.f(i1rVar.ordinal()) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ka3 ka3Var = jy9.g;
            o7l o7lVarN = phw.n(o7lVar, 20.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarN, c19.d.d(wceVar), pwt.a);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN2);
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
            i1r.Companion.getClass();
            h1r.a(i1rVar).a(phw.n(l7l.b, 12.0f), wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0a(i1rVar, o7lVar, i2, b2);
        }
    }

    public static final void n(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(29265582);
        int i3 = (wceVar.h(o7lVar) ? 32 : 16) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ka3 ka3Var = jy9.g;
            o7l o7lVarN = phw.n(o7lVar, 20.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarN, e19.d.d(wceVar), pwt.a);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN2);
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
            ofjVar.o(bx8.t, null, phw.n(l7l.b, 12.0f), m8g.ExtraSmall, x09.d, wceVar, 3504, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, (byte) 6);
        }
    }

    public static final void o(uyb uybVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(358307394);
        int i3 = (wceVar.j(uybVar) ? 4 : 2) | i2;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            p9q.n(uybVar.b, ut3.J0(phw.o(l7l.b, 150.0f, 150.0f), 0.0f, y29.E, 0.0f, 0.0f, 13), uybVar.e, wceVar, 0, 2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new syb(uybVar, i2, b2);
        }
    }

    public static final void p(c9e c9eVar, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i2) {
        int i3;
        c9eVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1967394387);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(c9eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarJ0 = ut3.J0(o41.O(yg8.n(o7lVarD, c19.d.d(wceVar), bb20.k)), 0.0f, 80.0f, 0.0f, 0.0f, 13);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            thj.s(c9eVar.a, null, sm30.M(new uvh(1.0f, true), mri.R(new if30(2), wceVar)), oie.b, null, oie.c, null, null, null, ofj.h, wceVar, 1597488, 48, 128936);
            wceVar = wceVar;
            bx9 bx9Var = q5j.a;
            String str = ((u7e) wceVar.n(bx9Var)).a;
            String str2 = c9eVar.d;
            cpy apyVar = c9eVar.m;
            if (apyVar == null) {
                apyVar = new apy("");
            }
            apy apyVarF = dpy.f(c9eVar.e);
            String str3 = c9eVar.f;
            apy apyVar2 = str3 != null ? new apy(str3) : null;
            boolean z = c9eVar.n;
            int i4 = i3 & 7168;
            int i5 = i3;
            boolean zH = ((i3 & 14) == 4) | ((i3 & 896) == 256) | (i4 == 2048) | wceVar.h(str);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                f32 f32Var = new f32(function1, function2, str, c9eVar, (byte) 8);
                wceVar.R0(f32Var);
                objO0 = f32Var;
            }
            Continuation continuation = null;
            k(str2, apyVar, apyVarF, apyVar2, z, function0, (Function0) objO0, ut3.H0(ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 24.0f, 0.0f, 32.0f, 5), 24.0f, 0.0f, 2), wceVar, ((i5 << 12) & 458752) | 12582912);
            wceVar.w(true);
            String str4 = ((u7e) wceVar.n(bx9Var)).a;
            Unit unit = Unit.a;
            boolean zH2 = wceVar.h(str4) | (i4 == 2048);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new hkd(str4, function2, continuation, (byte) 9);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) c9eVar, (Object) function0, (Object) function1, (b4e) function2, i2, (byte) 23);
        }
    }

    public static final void q(Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1418352313);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(phw.v(phw.e(l7lVar, 1.0f), 3), y29.G, 0.0f, 2), 0.0f, 0.0f, 0.0f, y29.E, 7);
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
            vlf.u.y(new bpy(R.string.route_directions_title), fk3.a.a(l7lVar, jy9.g), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            int i4 = i3;
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            b2 = 3;
            vlfVar.r(bx8.l, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), null, false, a8g.SMALL, null, null, function0, wceVar, ((i4 << 24) & 234881024) | 196608, 216);
            wceVar.w(true);
        } else {
            b2 = 3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i2, b2);
        }
    }

    public static final r7n r(t7n t7nVar) {
        t7nVar.getClass();
        if (t7nVar instanceof r7n) {
            return (r7n) t7nVar;
        }
        return null;
    }

    public static final h49 s(View view) {
        z530 z530Var;
        Context context = view.getContext();
        Context baseContext = context;
        while (true) {
            if (baseContext instanceof ContextWrapper) {
                if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
            }
            baseContext = null;
            break;
        }
        if (baseContext == null) {
            Configuration configuration = context.getResources().getConfiguration();
            n39 n39VarG = cn3.g(context);
            long jI = isg.i(configuration.screenWidthDp, configuration.screenHeightDp);
            long jL0 = n39VarG.L0(jI);
            return new h49((((long) ((int) Float.intBitsToFloat((int) (jL0 & 4294967295L)))) & 4294967295L) | (((long) ((int) Float.intBitsToFloat((int) (jL0 >> 32)))) << 32), jI);
        }
        x530.a.getClass();
        w530 w530Var = w530.a;
        y530 y530Var = w530.b;
        y530Var.getClass();
        ContextWrapper contextWrapper2 = (ContextWrapper) baseContext;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            z530Var = l39.c;
        } else {
            z530Var = i2 >= 30 ? kj3.c : gsv.v;
        }
        v530 v530VarI = z530Var.i(contextWrapper2, y530Var.b);
        long jHeight = (4294967295L & ((long) v530VarI.a().height())) | (((long) v530VarI.a().width()) << 32);
        return new h49(jHeight, cn3.g(baseContext).p(bb20.K0(jHeight)));
    }

    public static String t(r34 r34Var, Integer num, ArrayList arrayList) {
        if (num == null || !arrayList.contains("0") || !arrayList.contains("1")) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) r34Var.b("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() == 0 && ((Integer) r34Var.b("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        }
        return null;
    }

    public static int u(ByteBuffer byteBuffer, int i2, int i3) {
        int i4 = 0;
        while (i2 < i3) {
            int i5 = byteBuffer.get(i2) & 255;
            if (i4 >= 2 && i5 == 1) {
                return i2 - 2;
            }
            i4 = i5 == 0 ? i4 + 1 : 0;
            i2++;
        }
        return i3;
    }

    public static final String x(d7n d7nVar) {
        byte[] bytes = "cta".getBytes(Charsets.UTF_8);
        bytes.getClass();
        return String.valueOf(UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits());
    }

    public static final String y(e7n e7nVar) {
        byte[] bytes = "divider".getBytes(Charsets.UTF_8);
        bytes.getClass();
        return String.valueOf(UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits());
    }

    public static s7 z() {
        s7 s7Var = s7.c;
        if (s7Var != null) {
            return s7Var;
        }
        s7 s7Var2 = new s7((byte) 0);
        s7.c = s7Var2;
        return s7Var2;
    }

    public int A() {
        return R.string.download_area_download;
    }

    public boolean H() {
        return true;
    }

    public x8g v() {
        return dx8.r;
    }

    public e9g w() {
        return c9g.b;
    }
}
