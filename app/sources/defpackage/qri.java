package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qri {
    public static xsr a;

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
    public static final void A(or20 or20Var, boolean z, Function0 function0, Function0 function1, Function0 function2, boolean z2, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2;
        boolean z3;
        boolean z4;
        jy9 jy9Var = jy9.r;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(1084995054);
        int i2 = i | (wceVar3.f(or20Var.ordinal()) ? 4 : 2) | (wceVar3.i(z) ? 32 : 16) | (wceVar3.j(function0) ? 256 : 128) | (wceVar3.j(function1) ? 2048 : 1024) | (wceVar3.j(function2) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i2 |= wceVar3.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        byte b = 0;
        if (wceVar3.t0(i2 & 1, (74899 & i2) != 74898)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(new j42(y29.C, true, new e42(jy9.q, b)), jy9.m, wceVar3, 48);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, iduVarA, ik5.g);
            h7z.f(wceVar3, q2qVarP, ik5.f);
            h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar3, ik5.k);
            h7z.f(wceVar3, o7lVarF, ik5.d);
            if (or20Var == or20.Editing) {
                wceVar3.F0(-1915599973);
                if (z2) {
                    wceVar3.F0(-1915568694);
                    vlf vlfVar = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    z3 = true;
                    z4 = false;
                    vlfVar.r(gx8.p, uq50.d0(wceVar3, R.string.delete), uq50.d0(wceVar3, R.string.delete), null, false, null, null, null, function0, wceVar3, (i2 << 18) & 234881024, 248);
                    wceVar2 = wceVar3;
                    wceVar2.w(false);
                } else {
                    z3 = true;
                    z4 = false;
                    jy9Var.z(new bpy(R.string.delete), yjx.h(-1915202863, R.string.delete, wceVar3), function0, null, null, false, false, null, 0, 0, wceVar3, i2 & 896, 4088);
                    wceVar2 = wceVar3;
                    wceVar2.w(false);
                }
                wceVar2.w(z4);
            } else {
                wceVar2 = wceVar3;
                z3 = true;
                wceVar2.F0(-1914995504);
                wceVar2.w(false);
            }
            wce wceVar4 = wceVar2;
            jy9Var.y(new bpy(R.string.cancel), new bpy(R.string.cancel), function1, null, null, false, false, null, null, 0, 0, wceVar4, (i2 >> 3) & 896, 4088);
            jy9Var.y(new bpy(R.string.button_done), new bpy(R.string.button_done), function2, null, null, z, false, null, null, 0, 0, wceVar4, ((i2 >> 6) & 896) | ((i2 << 12) & 458752), 4056);
            wceVar = wceVar4;
            wceVar.w(z3);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk4(or20Var, z, function0, function1, function2, z2, i);
        }
    }

    public static final void B(ur20 ur20Var, nr20 nr20Var, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1093990098);
        int i2 = (wceVar.h(ur20Var) ? 4 : 2) | i | (wceVar.h(nr20Var) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            int i3 = i2 & 126;
            D(ur20Var, nr20Var, wceVar, i3);
            C(ur20Var, nr20Var, null, wceVar, i3, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(ur20Var, nr20Var, o7lVar, i, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x037d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0386  */
    /* JADX WARN: Code duplicated, block: B:105:0x038b  */
    /* JADX WARN: Code duplicated, block: B:106:0x038d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0394 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x039d  */
    /* JADX WARN: Code duplicated, block: B:115:0x03df  */
    /* JADX WARN: Code duplicated, block: B:116:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:119:0x03e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:123:0x041f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0422  */
    /* JADX WARN: Code duplicated, block: B:127:0x0427  */
    /* JADX WARN: Code duplicated, block: B:128:0x042a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0432 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x0439  */
    /* JADX WARN: Code duplicated, block: B:136:0x0464  */
    /* JADX WARN: Code duplicated, block: B:139:0x046e  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:58:0x0194  */
    /* JADX WARN: Code duplicated, block: B:59:0x0197  */
    /* JADX WARN: Code duplicated, block: B:62:0x019f  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x0259  */
    /* JADX WARN: Code duplicated, block: B:73:0x025b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0264  */
    /* JADX WARN: Code duplicated, block: B:82:0x0315  */
    /* JADX WARN: Code duplicated, block: B:83:0x0318  */
    /* JADX WARN: Code duplicated, block: B:86:0x0323  */
    /* JADX WARN: Code duplicated, block: B:87:0x0325  */
    /* JADX WARN: Code duplicated, block: B:90:0x032b  */
    /* JADX WARN: Code duplicated, block: B:91:0x032d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0335  */
    /* JADX WARN: Code duplicated, block: B:97:0x033a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [cpy, uoy] */
    /* JADX WARN: Type inference failed for: r14v1, types: [vlf] */
    /* JADX WARN: Type inference failed for: r14v3, types: [vlf] */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r7v5, types: [boolean] */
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
    public static final void C(ur20 ur20Var, nr20 nr20Var, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        byte b;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        trw trwVar;
        kmd kmdVar;
        String strC;
        Object objO0;
        pk5 pk5Var;
        vmd vmdVar;
        boolean zH;
        Object objO1;
        boolean zH2;
        Object objO2;
        Object objO3;
        Continuation continuation;
        vuh vuhVar;
        String str;
        mxt mxtVar;
        mxt mxtVar2;
        int i4;
        boolean z2;
        Object objO4;
        trw trwVar2;
        l7l l7lVar2;
        kmd kmdVar2;
        vmd vmdVar2;
        String str2;
        char c;
        char c2;
        mxt mxtVar3;
        l7l l7lVar3;
        float f;
        char c3;
        Object objO5;
        int i5;
        float f2;
        l7l l7lVar4;
        nr20 nr20Var2;
        l7l l7lVar5;
        mxt mxtVar4;
        mxt mxtVar5;
        char c4;
        int i6;
        char c5;
        ?? r1;
        Object objO6;
        pk5 pk5Var2;
        Boolean bool;
        ?? BooleanValue;
        char c6;
        Object objO7;
        int i7;
        l7l l7lVar6;
        char c7;
        Object objO8;
        trw trwVar3;
        kmd kmdVar3;
        int i8;
        int i9;
        int i10;
        Object objO9;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1779650870);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(ur20Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(nr20Var) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            b = 0;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                l7lVar = l7l.b;
                if (i11 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                trwVar = (trw) wceVar.n(lm5.q);
                kmdVar = (kmd) wceVar.n(lm5.i);
                String str3 = ur20Var.c;
                tr20 tr20Var = ur20Var.b;
                ?? E = dpy.e(R.string.edit_waypoint_title_hint, dpy.f(str3));
                strC = E.c(wceVar, 0);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new vmd();
                    wceVar.R0(objO0);
                }
                vmdVar = (vmd) objO0;
                zH = wceVar.h(tr20Var);
                objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new vos(ur20Var, trwVar, nr20Var, strC);
                    wceVar.R0(objO1);
                }
                Function0 function0 = (Function0) objO1;
                zH2 = wceVar.h(tr20Var);
                objO2 = wceVar.o0();
                if (zH2 || objO2 == pk5Var) {
                    objO2 = new sr20(trwVar, nr20Var, ur20Var, b);
                    wceVar.R0(objO2);
                }
                Function0 function1 = (Function0) objO2;
                Unit unit = Unit.a;
                objO3 = wceVar.o0();
                continuation = null;
                if (objO3 == pk5Var) {
                    objO3 = new j32(vmdVar, continuation, (byte) 6);
                    wceVar.R0(objO3);
                }
                isg.k(wceVar, unit, (Function2) objO3);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar4);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                int i12 = i3;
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
                ?? r14 = vlf.u;
                bpy bpyVar = new bpy(R.string.edit_waypoint_title_label);
                uiy uiyVar = uiy.Size200;
                r14.I(bpyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                zfx.b.getClass();
                float f3 = y29.A;
                e78.d(wceVar, phw.g(l7lVar, f3));
                ?? r15 = vlf.v;
                str = tr20Var.b;
                tiy tiyVar = tiy.Size200;
                o7l o7lVar5 = o7lVar4;
                mxtVar = new mxt((cpy) new bpy(R.string.edit_waypoint_title_max_characters_reached), (cpy) new bpy(R.string.edit_waypoint_title_max_characters_reached), (Integer) 40);
                if (ur20Var.d) {
                    mxtVar2 = mxtVar;
                } else {
                    mxtVar2 = null;
                }
                i4 = i12 & SyslogConstants.LOG_ALERT;
                if (i4 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO4 = wceVar.o0();
                if (!z2 || objO4 == pk5Var) {
                    trwVar2 = trwVar;
                    l7lVar2 = l7lVar;
                    kmdVar2 = kmdVar;
                    vmdVar2 = vmdVar;
                    str2 = str;
                    c = 1;
                    c2 = 0;
                    mxtVar3 = null;
                    f820 f820Var = new f820(1, nr20Var, nr20.class, "onWaypointNameUpdate", "onWaypointNameUpdate(Ljava/lang/String;)V", 0, (byte) 4);
                    wceVar.R0(f820Var);
                    objO4 = f820Var;
                } else {
                    trwVar2 = trwVar;
                    l7lVar2 = l7lVar;
                    kmdVar2 = kmdVar;
                    vmdVar2 = vmdVar;
                    str2 = str;
                    c = 1;
                    c2 = 0;
                    mxtVar3 = null;
                }
                l7lVar3 = l7lVar2;
                r15.M(p45.H(l7lVar3, vmdVar2), str2, null, mxtVar2, E, tiyVar, false, null, new fih(c2, c, 7, 115), null, null, (Function1) ((dfh) objO4), null, null, wceVar, 196608, 0, 14020);
                f = y29.C;
                r14.I(jwo.g(l7lVar3, f, wceVar, R.string.edit_waypoint_description_label), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                e78.d(wceVar, phw.g(l7lVar3, f3));
                String str4 = tr20Var.c;
                bpy bpyVar2 = new bpy(R.string.edit_waypoint_description_hint);
                if (i4 == 32) {
                    c3 = c;
                } else {
                    c3 = c2;
                }
                objO5 = wceVar.o0();
                if (c3 == 0 || objO5 == pk5Var) {
                    i5 = 7;
                    f2 = f;
                    l7lVar4 = l7lVar3;
                    nr20Var2 = nr20Var;
                    f820 f820Var2 = new f820(1, nr20Var2, nr20.class, "onWaypointDescriptionUpdate", "onWaypointDescriptionUpdate(Ljava/lang/String;)V", 0, (byte) 5);
                    wceVar.R0(f820Var2);
                    objO5 = f820Var2;
                } else {
                    f2 = f;
                    i5 = 7;
                    l7lVar4 = l7lVar3;
                    nr20Var2 = nr20Var;
                }
                r15.L(null, null, str4, bpyVar2, new fih(c2, c, i5, 115), null, 0, tiyVar, false, (Function1) ((dfh) objO5), null, null, wceVar, 100663296, 0, 6859);
                l7lVar5 = l7lVar4;
                r14.I(jwo.g(l7lVar5, f2, wceVar, R.string.edit_waypoint_coordinates_label), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                e78.d(wceVar, phw.g(l7lVar5, f3));
                String str5 = tr20Var.e;
                mxtVar4 = new mxt(new bpy(R.string.edit_waypoint_coordinate_invalid_coordinate_error), new bpy(R.string.edit_waypoint_coordinate_invalid_coordinate_error), 4);
                if (ur20Var.e) {
                    mxtVar5 = mxtVar3;
                } else {
                    mxtVar5 = mxtVar4;
                }
                fih fihVar = new fih(c2, c, i5, 115);
                if (i4 == 32) {
                    c4 = c;
                } else {
                    c4 = c2;
                }
                i6 = i12 & 14;
                if (i6 == 4) {
                    c5 = c;
                } else {
                    c5 = c2;
                }
                r1 = c4 | c5;
                objO6 = wceVar.o0();
                if (r1 == 0) {
                    pk5Var2 = pk5Var;
                    if (objO6 == pk5Var2) {
                    }
                    r15.M(null, str5, null, mxtVar5, null, tiyVar, false, null, fihVar, null, null, (Function1) objO6, null, null, wceVar, 196608, 0, 14037);
                    float f4 = y29.G;
                    e78.d(wceVar, phw.g(l7lVar5, f4));
                    bool = tr20Var.h;
                    if (bool != null) {
                        BooleanValue = bool.booleanValue();
                    } else {
                        BooleanValue = c;
                    }
                    if (i4 == 32) {
                        c6 = c;
                    } else {
                        c6 = c2;
                    }
                    objO7 = wceVar.o0();
                    if (c6 == 0 || objO7 == pk5Var2) {
                        i7 = i6;
                        l7lVar6 = l7lVar5;
                        f820 f820Var3 = new f820(1, nr20Var2, nr20.class, "onWaypointPrivacyToggle", "onWaypointPrivacyToggle(Z)V", 0, (byte) 6);
                        wceVar.R0(f820Var3);
                        objO7 = f820Var3;
                    } else {
                        i7 = i6;
                        l7lVar6 = l7lVar5;
                    }
                    wceVar = wceVar;
                    s(R.string.edit_waypoint_make_public, R.string.edit_waypoint_public_description, BooleanValue, (Function1) ((dfh) objO7), null, wceVar, 0);
                    e78.d(wceVar, phw.g(l7lVar6, y29.E));
                    boolean z3 = !tr20Var.i;
                    if (i4 == 32) {
                        c7 = c;
                    } else {
                        c7 = 0;
                    }
                    objO8 = wceVar.o0();
                    if (c7 == 0 || objO8 == pk5Var2) {
                        objO8 = new tc00(nr20Var2, (byte) 28);
                        wceVar.R0(objO8);
                    }
                    s(R.string.edit_waypoint_show_only_on_this_route, R.string.edit_waypoint_show_only_description, z3, (Function1) objO8, null, wceVar, 0);
                    e78.d(wceVar, phw.g(l7lVar6, f4));
                    or20 or20Var = ur20Var.a;
                    boolean z4 = ur20Var.f;
                    trwVar3 = trwVar2;
                    kmdVar3 = kmdVar2;
                    int i13 = (wceVar.h(trwVar3) ? 1 : 0) | (wceVar.j(kmdVar3) ? 1 : 0);
                    if (i4 == 32) {
                        i8 = c;
                    } else {
                        i8 = 0;
                    }
                    int i14 = i13 | i8;
                    if (i7 == 4) {
                        i9 = c;
                    } else {
                        i9 = 0;
                    }
                    i10 = i14 | i9;
                    objO9 = wceVar.o0();
                    if (i10 == 0 || objO9 == pk5Var2) {
                        sxs sxsVar = new sxs(trwVar3, kmdVar3, nr20Var2, ur20Var, HttpConstants.CR);
                        wceVar.R0(sxsVar);
                        objO9 = sxsVar;
                    }
                    z(or20Var, z4, (Function0) objO9, function1, function0, null, wceVar, 0);
                    jwo.t(l7lVar6, y29.D, wceVar, c);
                    o7lVar3 = o7lVar5;
                } else {
                    pk5Var2 = pk5Var;
                }
                objO6 = new z320(nr20Var2, ur20Var, (byte) 9);
                wceVar.R0(objO6);
                r15.M(null, str5, null, mxtVar5, null, tiyVar, false, null, fihVar, null, null, (Function1) objO6, null, null, wceVar, 196608, 0, 14037);
                float f5 = y29.G;
                e78.d(wceVar, phw.g(l7lVar5, f5));
                bool = tr20Var.h;
                if (bool != null) {
                    BooleanValue = bool.booleanValue();
                } else {
                    BooleanValue = c;
                }
                if (i4 == 32) {
                    c6 = c;
                } else {
                    c6 = c2;
                }
                objO7 = wceVar.o0();
                if (c6 == 0) {
                    i7 = i6;
                    l7lVar6 = l7lVar5;
                    f820 f820Var4 = new f820(1, nr20Var2, nr20.class, "onWaypointPrivacyToggle", "onWaypointPrivacyToggle(Z)V", 0, (byte) 6);
                    wceVar.R0(f820Var4);
                    objO7 = f820Var4;
                } else {
                    i7 = i6;
                    l7lVar6 = l7lVar5;
                    f820 f820Var5 = new f820(1, nr20Var2, nr20.class, "onWaypointPrivacyToggle", "onWaypointPrivacyToggle(Z)V", 0, (byte) 6);
                    wceVar.R0(f820Var5);
                    objO7 = f820Var5;
                }
                wceVar = wceVar;
                s(R.string.edit_waypoint_make_public, R.string.edit_waypoint_public_description, BooleanValue, (Function1) ((dfh) objO7), null, wceVar, 0);
                e78.d(wceVar, phw.g(l7lVar6, y29.E));
                boolean z5 = !tr20Var.i;
                if (i4 == 32) {
                    c7 = c;
                } else {
                    c7 = 0;
                }
                objO8 = wceVar.o0();
                if (c7 == 0) {
                    objO8 = new tc00(nr20Var2, (byte) 28);
                    wceVar.R0(objO8);
                } else {
                    objO8 = new tc00(nr20Var2, (byte) 28);
                    wceVar.R0(objO8);
                }
                s(R.string.edit_waypoint_show_only_on_this_route, R.string.edit_waypoint_show_only_description, z5, (Function1) objO8, null, wceVar, 0);
                e78.d(wceVar, phw.g(l7lVar6, f5));
                or20 or20Var2 = ur20Var.a;
                boolean z6 = ur20Var.f;
                trwVar3 = trwVar2;
                kmdVar3 = kmdVar2;
                int i15 = (wceVar.h(trwVar3) ? 1 : 0) | (wceVar.j(kmdVar3) ? 1 : 0);
                if (i4 == 32) {
                    i8 = c;
                } else {
                    i8 = 0;
                }
                int i16 = i15 | i8;
                if (i7 == 4) {
                    i9 = c;
                } else {
                    i9 = 0;
                }
                i10 = i16 | i9;
                objO9 = wceVar.o0();
                if (i10 == 0) {
                    sxs sxsVar2 = new sxs(trwVar3, kmdVar3, nr20Var2, ur20Var, HttpConstants.CR);
                    wceVar.R0(sxsVar2);
                    objO9 = sxsVar2;
                } else {
                    sxs sxsVar3 = new sxs(trwVar3, kmdVar3, nr20Var2, ur20Var, HttpConstants.CR);
                    wceVar.R0(sxsVar3);
                    objO9 = sxsVar3;
                }
                z(or20Var2, z6, (Function0) objO9, function1, function0, null, wceVar, 0);
                jwo.t(l7lVar6, y29.D, wceVar, c);
                o7lVar3 = o7lVar5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ga1((byte) 11, i, i2, o7lVar3, (Object) ur20Var, (Object) nr20Var);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        b = 0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            l7lVar = l7l.b;
            if (i11 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            trwVar = (trw) wceVar.n(lm5.q);
            kmdVar = (kmd) wceVar.n(lm5.i);
            String str6 = ur20Var.c;
            tr20 tr20Var2 = ur20Var.b;
            ?? E2 = dpy.e(R.string.edit_waypoint_title_hint, dpy.f(str6));
            strC = E2.c(wceVar, 0);
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new vmd();
                wceVar.R0(objO0);
            }
            vmdVar = (vmd) objO0;
            zH = wceVar.h(tr20Var2);
            objO1 = wceVar.o0();
            if (zH) {
                objO1 = new vos(ur20Var, trwVar, nr20Var, strC);
                wceVar.R0(objO1);
            } else {
                objO1 = new vos(ur20Var, trwVar, nr20Var, strC);
                wceVar.R0(objO1);
            }
            Function0 function2 = (Function0) objO1;
            zH2 = wceVar.h(tr20Var2);
            objO2 = wceVar.o0();
            if (zH2) {
                objO2 = new sr20(trwVar, nr20Var, ur20Var, b);
                wceVar.R0(objO2);
            } else {
                objO2 = new sr20(trwVar, nr20Var, ur20Var, b);
                wceVar.R0(objO2);
            }
            Function0 function3 = (Function0) objO2;
            Unit unit2 = Unit.a;
            objO3 = wceVar.o0();
            continuation = null;
            if (objO3 == pk5Var) {
                objO3 = new j32(vmdVar, continuation, (byte) 6);
                wceVar.R0(objO3);
            }
            isg.k(wceVar, unit2, (Function2) objO3);
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            int i17 = i3;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            ?? r16 = vlf.u;
            bpy bpyVar3 = new bpy(R.string.edit_waypoint_title_label);
            uiy uiyVar2 = uiy.Size200;
            r16.I(bpyVar3, null, null, null, uiyVar2, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            zfx.b.getClass();
            float f6 = y29.A;
            e78.d(wceVar, phw.g(l7lVar, f6));
            ?? r17 = vlf.v;
            str = tr20Var2.b;
            tiy tiyVar2 = tiy.Size200;
            o7l o7lVar6 = o7lVar4;
            mxtVar = new mxt((cpy) new bpy(R.string.edit_waypoint_title_max_characters_reached), (cpy) new bpy(R.string.edit_waypoint_title_max_characters_reached), (Integer) 40);
            if (ur20Var.d) {
                mxtVar2 = mxtVar;
            } else {
                mxtVar2 = null;
            }
            i4 = i17 & SyslogConstants.LOG_ALERT;
            if (i4 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO4 = wceVar.o0();
            if (z2) {
                trwVar2 = trwVar;
                l7lVar2 = l7lVar;
                kmdVar2 = kmdVar;
                vmdVar2 = vmdVar;
                str2 = str;
                c = 1;
                c2 = 0;
                mxtVar3 = null;
                f820 f820Var6 = new f820(1, nr20Var, nr20.class, "onWaypointNameUpdate", "onWaypointNameUpdate(Ljava/lang/String;)V", 0, (byte) 4);
                wceVar.R0(f820Var6);
                objO4 = f820Var6;
            } else {
                trwVar2 = trwVar;
                l7lVar2 = l7lVar;
                kmdVar2 = kmdVar;
                vmdVar2 = vmdVar;
                str2 = str;
                c = 1;
                c2 = 0;
                mxtVar3 = null;
                f820 f820Var7 = new f820(1, nr20Var, nr20.class, "onWaypointNameUpdate", "onWaypointNameUpdate(Ljava/lang/String;)V", 0, (byte) 4);
                wceVar.R0(f820Var7);
                objO4 = f820Var7;
            }
            l7lVar3 = l7lVar2;
            r17.M(p45.H(l7lVar3, vmdVar2), str2, null, mxtVar2, E2, tiyVar2, false, null, new fih(c2, c, 7, 115), null, null, (Function1) ((dfh) objO4), null, null, wceVar, 196608, 0, 14020);
            f = y29.C;
            r16.I(jwo.g(l7lVar3, f, wceVar, R.string.edit_waypoint_description_label), null, null, null, uiyVar2, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.g(l7lVar3, f6));
            String str7 = tr20Var2.c;
            bpy bpyVar4 = new bpy(R.string.edit_waypoint_description_hint);
            if (i4 == 32) {
                c3 = c;
            } else {
                c3 = c2;
            }
            objO5 = wceVar.o0();
            if (c3 == 0) {
                i5 = 7;
                f2 = f;
                l7lVar4 = l7lVar3;
                nr20Var2 = nr20Var;
                f820 f820Var8 = new f820(1, nr20Var2, nr20.class, "onWaypointDescriptionUpdate", "onWaypointDescriptionUpdate(Ljava/lang/String;)V", 0, (byte) 5);
                wceVar.R0(f820Var8);
                objO5 = f820Var8;
            } else {
                i5 = 7;
                f2 = f;
                l7lVar4 = l7lVar3;
                nr20Var2 = nr20Var;
                f820 f820Var9 = new f820(1, nr20Var2, nr20.class, "onWaypointDescriptionUpdate", "onWaypointDescriptionUpdate(Ljava/lang/String;)V", 0, (byte) 5);
                wceVar.R0(f820Var9);
                objO5 = f820Var9;
            }
            r17.L(null, null, str7, bpyVar4, new fih(c2, c, i5, 115), null, 0, tiyVar2, false, (Function1) ((dfh) objO5), null, null, wceVar, 100663296, 0, 6859);
            l7lVar5 = l7lVar4;
            r16.I(jwo.g(l7lVar5, f2, wceVar, R.string.edit_waypoint_coordinates_label), null, null, null, uiyVar2, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.g(l7lVar5, f6));
            String str8 = tr20Var2.e;
            mxtVar4 = new mxt(new bpy(R.string.edit_waypoint_coordinate_invalid_coordinate_error), new bpy(R.string.edit_waypoint_coordinate_invalid_coordinate_error), 4);
            if (ur20Var.e) {
                mxtVar5 = mxtVar4;
            } else {
                mxtVar5 = mxtVar3;
            }
            fih fihVar2 = new fih(c2, c, i5, 115);
            if (i4 == 32) {
                c4 = c;
            } else {
                c4 = c2;
            }
            i6 = i17 & 14;
            if (i6 == 4) {
                c5 = c;
            } else {
                c5 = c2;
            }
            r1 = c4 | c5;
            objO6 = wceVar.o0();
            if (r1 == 0) {
                pk5Var2 = pk5Var;
                if (objO6 == pk5Var2) {
                }
                r17.M(null, str8, null, mxtVar5, null, tiyVar2, false, null, fihVar2, null, null, (Function1) objO6, null, null, wceVar, 196608, 0, 14037);
                float f7 = y29.G;
                e78.d(wceVar, phw.g(l7lVar5, f7));
                bool = tr20Var2.h;
                if (bool != null) {
                    BooleanValue = bool.booleanValue();
                } else {
                    BooleanValue = c;
                }
                if (i4 == 32) {
                    c6 = c;
                } else {
                    c6 = c2;
                }
                objO7 = wceVar.o0();
                if (c6 == 0) {
                    i7 = i6;
                    l7lVar6 = l7lVar5;
                    f820 f820Var10 = new f820(1, nr20Var2, nr20.class, "onWaypointPrivacyToggle", "onWaypointPrivacyToggle(Z)V", 0, (byte) 6);
                    wceVar.R0(f820Var10);
                    objO7 = f820Var10;
                } else {
                    i7 = i6;
                    l7lVar6 = l7lVar5;
                    f820 f820Var11 = new f820(1, nr20Var2, nr20.class, "onWaypointPrivacyToggle", "onWaypointPrivacyToggle(Z)V", 0, (byte) 6);
                    wceVar.R0(f820Var11);
                    objO7 = f820Var11;
                }
                wceVar = wceVar;
                s(R.string.edit_waypoint_make_public, R.string.edit_waypoint_public_description, BooleanValue, (Function1) ((dfh) objO7), null, wceVar, 0);
                e78.d(wceVar, phw.g(l7lVar6, y29.E));
                boolean z7 = !tr20Var2.i;
                if (i4 == 32) {
                    c7 = c;
                } else {
                    c7 = 0;
                }
                objO8 = wceVar.o0();
                if (c7 == 0) {
                    objO8 = new tc00(nr20Var2, (byte) 28);
                    wceVar.R0(objO8);
                } else {
                    objO8 = new tc00(nr20Var2, (byte) 28);
                    wceVar.R0(objO8);
                }
                s(R.string.edit_waypoint_show_only_on_this_route, R.string.edit_waypoint_show_only_description, z7, (Function1) objO8, null, wceVar, 0);
                e78.d(wceVar, phw.g(l7lVar6, f7));
                or20 or20Var3 = ur20Var.a;
                boolean z8 = ur20Var.f;
                trwVar3 = trwVar2;
                kmdVar3 = kmdVar2;
                int i18 = (wceVar.h(trwVar3) ? 1 : 0) | (wceVar.j(kmdVar3) ? 1 : 0);
                if (i4 == 32) {
                    i8 = c;
                } else {
                    i8 = 0;
                }
                int i19 = i18 | i8;
                if (i7 == 4) {
                    i9 = c;
                } else {
                    i9 = 0;
                }
                i10 = i19 | i9;
                objO9 = wceVar.o0();
                if (i10 == 0) {
                    sxs sxsVar4 = new sxs(trwVar3, kmdVar3, nr20Var2, ur20Var, HttpConstants.CR);
                    wceVar.R0(sxsVar4);
                    objO9 = sxsVar4;
                } else {
                    sxs sxsVar5 = new sxs(trwVar3, kmdVar3, nr20Var2, ur20Var, HttpConstants.CR);
                    wceVar.R0(sxsVar5);
                    objO9 = sxsVar5;
                }
                z(or20Var3, z8, (Function0) objO9, function3, function2, null, wceVar, 0);
                jwo.t(l7lVar6, y29.D, wceVar, c);
                o7lVar3 = o7lVar6;
            } else {
                pk5Var2 = pk5Var;
            }
            objO6 = new z320(nr20Var2, ur20Var, (byte) 9);
            wceVar.R0(objO6);
            r17.M(null, str8, null, mxtVar5, null, tiyVar2, false, null, fihVar2, null, null, (Function1) objO6, null, null, wceVar, 196608, 0, 14037);
            float f8 = y29.G;
            e78.d(wceVar, phw.g(l7lVar5, f8));
            bool = tr20Var2.h;
            if (bool != null) {
                BooleanValue = bool.booleanValue();
            } else {
                BooleanValue = c;
            }
            if (i4 == 32) {
                c6 = c;
            } else {
                c6 = c2;
            }
            objO7 = wceVar.o0();
            if (c6 == 0) {
                i7 = i6;
                l7lVar6 = l7lVar5;
                f820 f820Var12 = new f820(1, nr20Var2, nr20.class, "onWaypointPrivacyToggle", "onWaypointPrivacyToggle(Z)V", 0, (byte) 6);
                wceVar.R0(f820Var12);
                objO7 = f820Var12;
            } else {
                i7 = i6;
                l7lVar6 = l7lVar5;
                f820 f820Var13 = new f820(1, nr20Var2, nr20.class, "onWaypointPrivacyToggle", "onWaypointPrivacyToggle(Z)V", 0, (byte) 6);
                wceVar.R0(f820Var13);
                objO7 = f820Var13;
            }
            wceVar = wceVar;
            s(R.string.edit_waypoint_make_public, R.string.edit_waypoint_public_description, BooleanValue, (Function1) ((dfh) objO7), null, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar6, y29.E));
            boolean z9 = !tr20Var2.i;
            if (i4 == 32) {
                c7 = c;
            } else {
                c7 = 0;
            }
            objO8 = wceVar.o0();
            if (c7 == 0) {
                objO8 = new tc00(nr20Var2, (byte) 28);
                wceVar.R0(objO8);
            } else {
                objO8 = new tc00(nr20Var2, (byte) 28);
                wceVar.R0(objO8);
            }
            s(R.string.edit_waypoint_show_only_on_this_route, R.string.edit_waypoint_show_only_description, z9, (Function1) objO8, null, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar6, f8));
            or20 or20Var4 = ur20Var.a;
            boolean z10 = ur20Var.f;
            trwVar3 = trwVar2;
            kmdVar3 = kmdVar2;
            int i110 = (wceVar.h(trwVar3) ? 1 : 0) | (wceVar.j(kmdVar3) ? 1 : 0);
            if (i4 == 32) {
                i8 = c;
            } else {
                i8 = 0;
            }
            int i111 = i110 | i8;
            if (i7 == 4) {
                i9 = c;
            } else {
                i9 = 0;
            }
            i10 = i111 | i9;
            objO9 = wceVar.o0();
            if (i10 == 0) {
                sxs sxsVar6 = new sxs(trwVar3, kmdVar3, nr20Var2, ur20Var, HttpConstants.CR);
                wceVar.R0(sxsVar6);
                objO9 = sxsVar6;
            } else {
                sxs sxsVar7 = new sxs(trwVar3, kmdVar3, nr20Var2, ur20Var, HttpConstants.CR);
                wceVar.R0(sxsVar7);
                objO9 = sxsVar7;
            }
            z(or20Var4, z10, (Function0) objO9, function3, function2, null, wceVar, 0);
            jwo.t(l7lVar6, y29.D, wceVar, c);
            o7lVar3 = o7lVar6;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 11, i, i2, o7lVar3, (Object) ur20Var, (Object) nr20Var);
        }
    }

    public static final void D(ur20 ur20Var, nr20 nr20Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1220214725);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ur20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(nr20Var) ? 32 : 16;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            trw trwVar = (trw) wceVar.n(lm5.q);
            boolean zH = wceVar.h(ur20Var.b);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new sr20(trwVar, nr20Var, ur20Var, b);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            int i3 = ((i2 & SyslogConstants.LOG_ALERT) == 32 ? (byte) 1 : (byte) 0) | ((i2 & 14) != 4 ? (byte) 0 : (byte) 1);
            Object objO1 = wceVar.o0();
            if (i3 != 0 || objO1 == pk5Var) {
                objO1 = new xp10(nr20Var, ur20Var, (byte) 7);
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            g50 g50Var = ur20Var.b.g;
            if (g50Var == null) {
                g50Var = g50.OTHER;
            }
            b(function0, function1, g50Var, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(ur20Var, nr20Var, i, (byte) 15);
        }
    }

    public static final void E(wr20 wr20Var, nr20 nr20Var, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wr20Var.getClass();
        nr20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-369897513);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(wr20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(nr20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (wr20Var instanceof vr20) {
            wceVar.F0(1010783323);
            wceVar.w(false);
        } else {
            if (!(wr20Var instanceof ur20)) {
                throw yjx.p(wceVar, 1010781987, false);
            }
            wceVar.F0(1269578934);
            w2l.k.N0(szr.K(-361550982, wceVar, new htz(wr20Var, nr20Var, szr.L(wceVar), (byte) 6)), null, function1, 0L, wceVar, (i2 & 896) | 24582);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(wr20Var, nr20Var, function1, i, (byte) 12);
        }
    }

    public static final void F(wr20 wr20Var, nr20 nr20Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wr20Var.getClass();
        nr20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-901742176);
        int i2 = (wceVar.h(wr20Var) ? 4 : 2) | i | (wceVar.h(nr20Var) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = wr20Var instanceof ur20;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(1219485817);
                C((ur20) wr20Var, nr20Var, ut3.H0(l7lVar, y29.G, 0.0f, 2), wceVar, i2 & 126, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1219678978);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pr20(wr20Var, nr20Var, o7lVar2, i, (byte) 0);
        }
    }

    public static final void G(wr20 wr20Var, nr20 nr20Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wr20Var.getClass();
        nr20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-360220587);
        int i2 = i | (wceVar.h(wr20Var) ? 4 : 2) | (wceVar.h(nr20Var) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = wr20Var instanceof ur20;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(1791981428);
                o7l o7lVarH0 = ut3.H0(l7lVar, y29.G, 0.0f, 2);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
                D((ur20) wr20Var, nr20Var, wceVar, i2 & 126);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(1792159213);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pr20(wr20Var, nr20Var, o7lVar2, i, (byte) 1);
        }
    }

    public static final void H(apy apyVar, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-18923523);
        int i2 = i | (wceVar.h(apyVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.C;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            o7l o7lVarF0 = ut3.F0(uq50.m(phw.e(l7l.b, 1.0f), 1.0f, hz8.d.d(wceVar), bb20.k), f);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
            vlf.u.y(apyVar, new e0g(jy9.p), null, null, null, null, null, 0, 0, null, wceVar, i2 & 14, 0, 1020);
            hza.i(6, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(apyVar, gh5Var, i);
        }
    }

    public static String I(String str) {
        String strDecode = Uri.decode(str);
        strDecode.getClass();
        return strDecode;
    }

    public static final float J(h0p h0pVar) {
        return h0pVar.k().e == lbo.Horizontal ? Float.intBitsToFloat((int) (h0pVar.q() >> 32)) : Float.intBitsToFloat((int) (h0pVar.q() & 4294967295L));
    }

    public static final hg1 K(opv opvVar, bos bosVar) {
        Object obj = null;
        if (bosVar.c() == null) {
            k530.l("Nullability annotations on unbounded wildcards aren't supported");
            return null;
        }
        Iterator it = new hxh(opvVar, bosVar, false).iterator();
        loop0: while (true) {
            o1d o1dVar = (o1d) it;
            if (!o1dVar.hasNext()) {
                break;
            }
            Object next = o1dVar.next();
            hg1 hg1Var = (hg1) next;
            for (evd evdVar : o6h.b) {
                if (Intrinsics.f(hg1Var.e(), evdVar)) {
                    obj = next;
                    break loop0;
                }
            }
        }
        return (hg1) obj;
    }

    public static final oyu L(int i, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((oyu) arrayList.get(i2)).b == i) {
                return (oyu) arrayList.get(i2);
            }
        }
        return null;
    }

    public static cpy M(y20 y20Var, Function1 function1) {
        y20Var.getClass();
        if (y20Var instanceof x20) {
            return (cpy) function1.invoke(y20Var);
        }
        if (y20Var instanceof u20) {
            m10 m10Var = ((u20) y20Var).b;
            return new voy(R.string.mod_upsell_default_pricing_standard_offer, new apy(m10Var.b.c), new apy(mri.H(m10Var)));
        }
        if (y20Var instanceof e20) {
            e20 e20Var = (e20) y20Var;
            return new voy(R.string.mod_upsell_default_pricing_promo_offer, new apy(e20Var.c.c), new apy(e20Var.b.b.c));
        }
        k530.a();
        return null;
    }

    public static final Float N(whv whvVar) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        Object objG = whvVar.b.g(vhv.C);
        if (objG == null) {
            objG = null;
        }
        j7 j7Var = (j7) objG;
        if (j7Var == null || (function1 = (Function1) j7Var.b) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    public static final eny O(whv whvVar) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        Object objG = whvVar.b.g(vhv.a);
        if (objG == null) {
            objG = null;
        }
        j7 j7Var = (j7) objG;
        if (j7Var == null || (function1 = (Function1) j7Var.b) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (eny) arrayList.get(0);
    }

    public static final boolean P(e5h e5hVar) {
        return (e5hVar instanceof q4e) && Intrinsics.f(e5hVar.o(n6h.I), Boolean.TRUE);
    }

    public static final boolean Q(dyg dygVar) {
        return ((c1) dygVar.e).invoke(o6h.a) == z5t.STRICT;
    }

    public static final boolean R(h0p h0pVar, float f) {
        h0pVar.k().getClass();
        return !(((h0pVar.r() ? -f : J(h0pVar)) > 0.0f ? 1 : ((h0pVar.r() ? -f : J(h0pVar)) == 0.0f ? 0 : -1)) > 0);
    }

    public static Uri S(String str) {
        str.getClass();
        Uri uri = Uri.parse(str);
        uri.getClass();
        return uri;
    }

    public static final kr0 T(rpt rptVar) {
        if (rptVar == null) {
            return null;
        }
        if (rptVar instanceof ppt) {
            return kr0.MobileStarRating;
        }
        if (rptVar instanceof npt) {
            return kr0.MobileAddPhotos;
        }
        if (rptVar instanceof qpt) {
            return kr0.MobileTextReview;
        }
        if (rptVar instanceof lpt) {
            return kr0.MobileTrailConditions;
        }
        if (rptVar instanceof mpt) {
            return kr0.MobileDifficultyChips;
        }
        if (rptVar instanceof opt) {
            return kr0.MobileParkingChip;
        }
        k530.a();
        return null;
    }

    public static final Object U(Function2 function2) {
        Thread.interrupted();
        return gn1.U(h.b, new jit((Object) function2, (Continuation) null, (byte) 9));
    }

    public static final ra1 V(za1 za1Var, int i) {
        Object next;
        Iterator<T> it = za1Var.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((bvh) ((Map.Entry) next).getKey()).c != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (ra1) entry.getValue();
        }
        return null;
    }

    public static final String W(char c) {
        String strValueOf = String.valueOf(c);
        strValueOf.getClass();
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        upperCase.getClass();
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        String lowerCase = upperCase.substring(1).toLowerCase(locale);
        lowerCase.getClass();
        return cCharAt + lowerCase;
    }

    public static final jj1 X(f2t f2tVar) {
        f2tVar.getClass();
        int i = k2t.c[f2tVar.ordinal()];
        if (i == 1) {
            return jj1.ExplorePage;
        }
        if (i == 2) {
            return jj1.ForYouPage;
        }
        if (i == 3) {
            return jj1.DisablingAutoRenew;
        }
        if (i == 4) {
            return jj1.ReiAnnualOptIn;
        }
        if (i == 5) {
            return jj1.DeepLink;
        }
        k530.a();
        return null;
    }

    public static final zt8 Y(dp20 dp20Var) {
        dp20Var.getClass();
        zt8 zt8Var = (zt8) m5h.d.get(dp20Var);
        return zt8Var == null ? a79.g(dp20Var) : zt8Var;
    }

    public static final String Z(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        if (i == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    public static final void a(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-737166135);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), o7lVar, false, null, null, null, function0, wceVar, 3072 | ((i2 << 24) & 234881024), 240);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function0, o7lVar, i, (byte) 8);
        }
    }

    public static final ArrayList a0(Set set) {
        Object fctVar;
        Set<String> set2 = set;
        ArrayList arrayList = new ArrayList(jz4.q(10, set2));
        for (String str : set2) {
            try {
                ect ectVar = gct.c;
                fr0 fr0Var = gr0.Companion;
                String strO = zi3.o(str);
                fr0Var.getClass();
                fctVar = fr0.a(strO);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (gct.b(fctVar) != null) {
                fctVar = gr0.Unknown;
            }
            arrayList.add((gr0) fctVar);
        }
        return arrayList;
    }

    public static final void b(Function0 function0, Function0 function1, g50 g50Var, rk5 rk5Var, int i) {
        Function0 function2;
        Function0 function3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(76799366);
        int i2 = i | (wceVar2.j(function0) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.f(g50Var.ordinal()) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            trw trwVar = (trw) wceVar2.n(lm5.q);
            kmd kmdVar = (kmd) wceVar2.n(lm5.i);
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.l;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, y29.E, 7);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            ja3 ja3Var2 = jy9.m;
            float f = y29.D;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            uvh uvhVar = new uvh(1.0f, true);
            idu iduVarA2 = hdu.a(j42Var, ja3Var2, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, uvhVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            ofj ofjVar2 = ofj.p;
            x8g x8gVarH = mu20.h(g50Var);
            mx8 mx8Var = zfx.a;
            e19 e19Var = e19.d;
            m8g m8gVar = m8g.Medium;
            o7l o7lVarN = yg8.n(hzg.i(phw.n(l7lVar, 60.0f), pwt.a), k09.d.d(wceVar2), bb20.k);
            zfx.b.getClass();
            ofjVar2.h(x8gVarH, null, ut3.F0(o7lVarN, f), m8gVar, e19Var, wceVar2, 3120, 0);
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            vlf.u.y(new bpy(mu20.i(g50Var)), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
            egc egcVar = egc.p;
            bpy bpyVar = new bpy(R.string.custom_route_waypoints_category_change_category_title);
            boolean zH = wceVar2.h(trwVar) | wceVar2.j(kmdVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                function3 = function1;
                objO0 = new qr20(trwVar, kmdVar, function3, (byte) 0);
                wceVar2.R0(objO0);
            } else {
                function3 = function1;
            }
            egcVar.x(bpyVar, null, null, null, (Function0) objO0, 0, 0, wceVar2, 0, 110);
            wceVar = wceVar2;
            wceVar.w(true);
            wceVar.w(true);
            function2 = function0;
            a((i2 & 14) | 48, wceVar, ut3.J0(l7lVar, 0.0f, 6.0f, 0.0f, 0.0f, 13), function2);
            wceVar.w(true);
        } else {
            function2 = function0;
            function3 = function1;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(function2, function3, g50Var, i);
        }
    }

    public static final void c(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2023328976);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarX = isg.X(o7lVar, 24.0f, pwt.b(8.0f), false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarX, fy8.d.d(wceVar), pwt.b(8.0f)), 24.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            o7l o7lVarN = phw.n(l7lVar, 48.0f);
            l29 l29Var = l29.d;
            mgr.b(o7lVarN, l29Var.d(wceVar), 4.0f, 0L, 0, wceVar, 390, 24);
            e78.d(wceVar, phw.r(l7lVar, 24.0f));
            vlf.u.I(new bpy(R.string.message_sending_log_in), null, new uhy(5), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 994);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i, (byte) 18);
        }
    }

    public static final void d(o5o o5oVar, s5o s5oVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(853176503);
        b1 b1Var = wceVar.a;
        w04 w04Var = new w04((toj) b1Var, o5oVar, s5oVar, (byte) 2);
        wceVar.G0(1886828752);
        if (!(b1Var instanceof toj)) {
            al6.s0();
            throw null;
        }
        wceVar.B0();
        if (wceVar.S) {
            wceVar.o(new dni(w04Var, (byte) 12));
        } else {
            wceVar.U0();
        }
        h7z.h(wceVar, o5oVar, va1.z);
        h7z.h(wceVar, s5oVar, va1.A);
        wceVar.w(true);
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(o5oVar, s5oVar, i, (byte) 8);
    }

    public static final void e(final gb4 gb4Var, r1w r1wVar, Function1 function1, Function1 function2, Function1 function3, boolean z, rk5 rk5Var, int i) {
        int i2;
        r1w r1wVar2;
        int i3;
        final r1w r1wVar3 = r1wVar;
        gb4Var.getClass();
        r1wVar3.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-119328513);
        int i4 = i & 6;
        byte b = 4;
        fk3 fk3Var = fk3.a;
        if (i4 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(gb4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(r1wVar3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        final byte b2 = 1;
        final byte b3 = 0;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            boolean z2 = gb4Var instanceof za4;
            l7l l7lVar = l7l.b;
            pk5 pk5Var = qk5.a;
            if (z2) {
                wceVar.F0(1317539150);
                di diVar = ((za4) gb4Var).a;
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new guk(b);
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new guk((byte) 5);
                    wceVar.R0(objO1);
                }
                sm30.a(diVar, function0, (Function0) objO1, phw.d(l7lVar, 1.0f), null, wceVar, 3504, 16);
                isi.l(r1wVar3.b, null, true, false, wceVar, (i2 & 14) | 3072, 10);
                wceVar.w(false);
            } else {
                if (gb4Var instanceof bb4) {
                    wceVar.F0(1317958797);
                    String str = ((bb4) gb4Var).a;
                    b2 = (i2 & 7168) != 2048 ? (byte) 0 : (byte) 1;
                    Object objO2 = wceVar.o0();
                    if (b2 != 0 || objO2 == pk5Var) {
                        objO2 = new k5a(function1, (byte) 24);
                        wceVar.R0(objO2);
                    }
                    p45.c(zwk.e(str, (Function1) objO2, wceVar), null, phw.d(l7lVar, 1.0f), null, ofj.g, wceVar, 1573296, 3512);
                    isi.l(r1wVar3.b, null, true, true, wceVar, (i2 & 14) | 27648, 2);
                    wceVar.w(false);
                } else {
                    if (gb4Var instanceof cb4) {
                        wceVar.F0(1318736277);
                        o7l o7lVarA = fk3Var.a(l7lVar, jy9.g);
                        final byte b4 = 3;
                        gh5 gh5VarK = szr.K(-1089824102, wceVar, new Function2() { // from class: gyk
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                byte b5 = b4;
                                gb4 gb4Var2 = gb4Var;
                                rk5 rk5Var2 = (rk5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                switch (b5) {
                                    case 0:
                                        wce wceVar2 = (wce) rk5Var2;
                                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            gfj.M(((db4) gb4Var2).a, wceVar2, 0);
                                        } else {
                                            wceVar2.w0();
                                        }
                                        break;
                                    case 1:
                                        wce wceVar3 = (wce) rk5Var2;
                                        if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            r9j.y(((fb4) gb4Var2).a, wceVar3, 0);
                                        } else {
                                            wceVar3.w0();
                                        }
                                        break;
                                    case 2:
                                        wce wceVar4 = (wce) rk5Var2;
                                        if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            p510.m(((xa4) gb4Var2).a, wceVar4, 0);
                                        } else {
                                            wceVar4.w0();
                                        }
                                        break;
                                    default:
                                        wce wceVar5 = (wce) rk5Var2;
                                        if (wceVar5.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            c8j.e(((cb4) gb4Var2).a, wceVar5, 0);
                                        } else {
                                            wceVar5.w0();
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        int i5 = i2 >> 3;
                        i3 = i2;
                        d8j.f((cb4) gb4Var, r1wVar, function3, o7lVarA, z, gh5VarK, wceVar, (57344 & (i2 >> 6)) | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 14) | 196608 | ((i2 >> 9) & 896), 0);
                        r1wVar3 = r1wVar;
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        i3 = i2;
                        if (gb4Var instanceof eb4) {
                            wceVar.F0(1319221303);
                            int i6 = i3 >> 3;
                            d8j.f(gb4Var, r1wVar3, function3, null, z, szr.K(-39954887, wceVar, new Function2() { // from class: hyk
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    byte b5 = b2;
                                    r1w r1wVar4 = r1wVar3;
                                    rk5 rk5Var2 = (rk5) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    switch (b5) {
                                        case 0:
                                            wce wceVar2 = (wce) rk5Var2;
                                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                z0v.i(r1wVar4.b, wceVar2, 0);
                                            } else {
                                                wceVar2.w0();
                                            }
                                            break;
                                        default:
                                            wce wceVar3 = (wce) rk5Var2;
                                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                x2j.w(r1wVar4.b, wceVar3, 0);
                                            } else {
                                                wceVar3.w0();
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            }), wceVar, (i6 & SyslogConstants.LOG_ALERT) | (i6 & 14) | 196608 | ((i3 >> 9) & 896) | ((i3 >> 6) & 57344), 8);
                            wceVar.w(false);
                        } else if (gb4Var instanceof wa4) {
                            wceVar.F0(1319661379);
                            int i7 = i3 >> 3;
                            d8j.f(gb4Var, r1wVar3, function3, null, z, szr.K(1009914328, wceVar, new Function2() { // from class: iyk
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    r1w r1wVar4 = r1wVar3;
                                    gb4 gb4Var2 = gb4Var;
                                    rk5 rk5Var2 = (rk5) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    switch (b5) {
                                        case 0:
                                            wce wceVar2 = (wce) rk5Var2;
                                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                kf60.c(0, wceVar2, r1wVar4.b, ((wa4) gb4Var2).a);
                                            } else {
                                                wceVar2.w0();
                                            }
                                            break;
                                        default:
                                            wce wceVar3 = (wce) rk5Var2;
                                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                ab4 ab4Var = (ab4) gb4Var2;
                                                tsi.m(ab4Var.a, ab4Var.b, r1wVar4.b, wceVar3, 0);
                                            } else {
                                                wceVar3.w0();
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            }), wceVar, (i7 & SyslogConstants.LOG_ALERT) | (i7 & 14) | 196608 | ((i3 >> 9) & 896) | ((i3 >> 6) & 57344), 8);
                            wceVar.w(false);
                        } else if (gb4Var instanceof ab4) {
                            wceVar.F0(1320147583);
                            int i8 = i3 >> 3;
                            d8j.f(gb4Var, r1wVar3, function3, null, z, szr.K(2059783543, wceVar, new Function2() { // from class: iyk
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    byte b5 = b2;
                                    r1w r1wVar4 = r1wVar3;
                                    gb4 gb4Var2 = gb4Var;
                                    rk5 rk5Var2 = (rk5) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    switch (b5) {
                                        case 0:
                                            wce wceVar2 = (wce) rk5Var2;
                                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                kf60.c(0, wceVar2, r1wVar4.b, ((wa4) gb4Var2).a);
                                            } else {
                                                wceVar2.w0();
                                            }
                                            break;
                                        default:
                                            wce wceVar3 = (wce) rk5Var2;
                                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                ab4 ab4Var = (ab4) gb4Var2;
                                                tsi.m(ab4Var.a, ab4Var.b, r1wVar4.b, wceVar3, 0);
                                            } else {
                                                wceVar3.w0();
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            }), wceVar, (i8 & SyslogConstants.LOG_ALERT) | (i8 & 14) | 196608 | ((i3 >> 9) & 896) | ((i3 >> 6) & 57344), 8);
                            wceVar.w(false);
                        } else {
                            if (gb4Var instanceof ya4) {
                                wceVar.F0(1320706482);
                                int i9 = i3 >> 3;
                                d8j.f(gb4Var, r1wVar3, function3, null, z, szr.K(-1185314538, wceVar, new Function2() { // from class: hyk
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        byte b5 = b3;
                                        r1w r1wVar4 = r1wVar3;
                                        rk5 rk5Var2 = (rk5) obj;
                                        int iIntValue = ((Integer) obj2).intValue();
                                        switch (b5) {
                                            case 0:
                                                wce wceVar2 = (wce) rk5Var2;
                                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    z0v.i(r1wVar4.b, wceVar2, 0);
                                                } else {
                                                    wceVar2.w0();
                                                }
                                                break;
                                            default:
                                                wce wceVar3 = (wce) rk5Var2;
                                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    x2j.w(r1wVar4.b, wceVar3, 0);
                                                } else {
                                                    wceVar3.w0();
                                                }
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                }), wceVar, (i9 & SyslogConstants.LOG_ALERT) | (i9 & 14) | 196608 | ((i3 >> 9) & 896) | ((i3 >> 6) & 57344), 8);
                                wceVar.w(false);
                            } else if (gb4Var instanceof fb4) {
                                wceVar.F0(1321153812);
                                int i10 = i3 >> 3;
                                d8j.f(gb4Var, r1wVar, function3, null, z, szr.K(-135445323, wceVar, new Function2() { // from class: gyk
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        byte b5 = b2;
                                        gb4 gb4Var2 = gb4Var;
                                        rk5 rk5Var2 = (rk5) obj;
                                        int iIntValue = ((Integer) obj2).intValue();
                                        switch (b5) {
                                            case 0:
                                                wce wceVar2 = (wce) rk5Var2;
                                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    gfj.M(((db4) gb4Var2).a, wceVar2, 0);
                                                } else {
                                                    wceVar2.w0();
                                                }
                                                break;
                                            case 1:
                                                wce wceVar3 = (wce) rk5Var2;
                                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    r9j.y(((fb4) gb4Var2).a, wceVar3, 0);
                                                } else {
                                                    wceVar3.w0();
                                                }
                                                break;
                                            case 2:
                                                wce wceVar4 = (wce) rk5Var2;
                                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    p510.m(((xa4) gb4Var2).a, wceVar4, 0);
                                                } else {
                                                    wceVar4.w0();
                                                }
                                                break;
                                            default:
                                                wce wceVar5 = (wce) rk5Var2;
                                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    c8j.e(((cb4) gb4Var2).a, wceVar5, 0);
                                                } else {
                                                    wceVar5.w0();
                                                }
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                }), wceVar, (i10 & SyslogConstants.LOG_ALERT) | (i10 & 14) | 196608 | ((i3 >> 9) & 896) | ((i3 >> 6) & 57344), 8);
                                wceVar.w(false);
                            } else if (gb4Var instanceof db4) {
                                wceVar.F0(1321595190);
                                int i11 = i3 >> 3;
                                d8j.f(gb4Var, r1wVar, function3, null, z, szr.K(914423892, wceVar, new Function2() { // from class: gyk
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        byte b5 = b3;
                                        gb4 gb4Var2 = gb4Var;
                                        rk5 rk5Var2 = (rk5) obj;
                                        int iIntValue = ((Integer) obj2).intValue();
                                        switch (b5) {
                                            case 0:
                                                wce wceVar2 = (wce) rk5Var2;
                                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    gfj.M(((db4) gb4Var2).a, wceVar2, 0);
                                                } else {
                                                    wceVar2.w0();
                                                }
                                                break;
                                            case 1:
                                                wce wceVar3 = (wce) rk5Var2;
                                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    r9j.y(((fb4) gb4Var2).a, wceVar3, 0);
                                                } else {
                                                    wceVar3.w0();
                                                }
                                                break;
                                            case 2:
                                                wce wceVar4 = (wce) rk5Var2;
                                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    p510.m(((xa4) gb4Var2).a, wceVar4, 0);
                                                } else {
                                                    wceVar4.w0();
                                                }
                                                break;
                                            default:
                                                wce wceVar5 = (wce) rk5Var2;
                                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    c8j.e(((cb4) gb4Var2).a, wceVar5, 0);
                                                } else {
                                                    wceVar5.w0();
                                                }
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                }), wceVar, (i11 & SyslogConstants.LOG_ALERT) | (i11 & 14) | 196608 | ((i3 >> 9) & 896) | ((i3 >> 6) & 57344), 8);
                                wceVar.w(false);
                            } else {
                                if (!(gb4Var instanceof xa4)) {
                                    throw yjx.p(wceVar, 1289430677, false);
                                }
                                wceVar.F0(1322057927);
                                final byte b5 = 2;
                                int i12 = i3 >> 3;
                                d8j.f(gb4Var, r1wVar, function3, null, false, szr.K(1964293107, wceVar, new Function2() { // from class: gyk
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        byte b6 = b5;
                                        gb4 gb4Var2 = gb4Var;
                                        rk5 rk5Var2 = (rk5) obj;
                                        int iIntValue = ((Integer) obj2).intValue();
                                        switch (b6) {
                                            case 0:
                                                wce wceVar2 = (wce) rk5Var2;
                                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    gfj.M(((db4) gb4Var2).a, wceVar2, 0);
                                                } else {
                                                    wceVar2.w0();
                                                }
                                                break;
                                            case 1:
                                                wce wceVar3 = (wce) rk5Var2;
                                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    r9j.y(((fb4) gb4Var2).a, wceVar3, 0);
                                                } else {
                                                    wceVar3.w0();
                                                }
                                                break;
                                            case 2:
                                                wce wceVar4 = (wce) rk5Var2;
                                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    p510.m(((xa4) gb4Var2).a, wceVar4, 0);
                                                } else {
                                                    wceVar4.w0();
                                                }
                                                break;
                                            default:
                                                wce wceVar5 = (wce) rk5Var2;
                                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    c8j.e(((cb4) gb4Var2).a, wceVar5, 0);
                                                } else {
                                                    wceVar5.w0();
                                                }
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                }), wceVar, (i12 & SyslogConstants.LOG_ALERT) | (i12 & 14) | 221184 | ((i3 >> 9) & 896), 8);
                                r1wVar2 = r1wVar;
                                if (z) {
                                    wceVar.F0(1322565862);
                                    i1r i1rVar = ((xa4) gb4Var).b.a;
                                    o7l o7lVarA2 = fk3Var.a(l7lVar, jy9.c);
                                    float f = y29.E;
                                    zvz.h(i1rVar, ut3.J0(o7lVarA2, f, f, 0.0f, 0.0f, 12), wceVar, 0);
                                    wceVar.w(false);
                                } else {
                                    wceVar.F0(1322901251);
                                    wceVar.w(false);
                                }
                                wceVar.w(false);
                            }
                            r1wVar2 = r1wVar;
                        }
                    }
                    r1wVar2 = r1wVar3;
                }
                wce wceVar2 = wceVar;
                thj.d(r1wVar2.b, function2, false, null, wceVar2, (i3 >> 9) & SyslogConstants.LOG_ALERT, 12);
                wceVar = wceVar2;
            }
            r1wVar2 = r1wVar3;
            i3 = i2;
            wce wceVar3 = wceVar;
            thj.d(r1wVar2.b, function2, false, null, wceVar3, (i3 >> 9) & SyslogConstants.LOG_ALERT, 12);
            wceVar = wceVar3;
        } else {
            r1wVar2 = r1wVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq((Object) gb4Var, (Object) r1wVar2, (Object) function1, (Object) function2, function3, z, i, (byte) 10);
        }
    }

    public static final void f(mjl mjlVar, Function1 function1, Function0 function0, rk5 rk5Var, int i) {
        fhl fhlVar;
        Boolean bool;
        mjlVar.getClass();
        ajl ajlVar = mjlVar.a;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-561236609);
        int i2 = i | (wceVar.h(mjlVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            String permissionString = ajlVar.a.getPermissionString();
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new edc(uhlVar, (byte) 24);
                wceVar.R0(objO1);
            }
            fhl fhlVarL = l3j.L(permissionString, (Function1) objO1, wceVar, 0);
            hxp hxpVarB = fhlVarL.b();
            Boolean bool2 = (Boolean) uhlVar.getValue();
            bool2.booleanValue();
            boolean zH = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(fhlVarL);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                fhlVar = fhlVarL;
                bool = bool2;
                lw1 lw1Var = new lw1(function1, mjlVar, fhlVar, uhlVar, null, (byte) 1);
                wceVar.R0(lw1Var);
                objO2 = lw1Var;
            } else {
                fhlVar = fhlVarL;
                bool = bool2;
            }
            isg.l(hxpVarB, bool, ajlVar, (Function2) objO2, wceVar);
            Unit unit = Unit.a;
            boolean zH2 = wceVar.h(fhlVar) | ((i2 & 896) == 256);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new rhm(fhlVar, function0, null, (byte) 15);
                wceVar.R0(objO3);
            }
            isg.k(wceVar, unit, (Function2) objO3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) mjlVar, (Object) function1, function0, i, (byte) 29);
        }
    }

    public static final void g(String str, String str2, rk5 rk5Var, int i) {
        int i2;
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-99101841);
        if ((i & 48) == 0) {
            i2 = (wceVar.h(str2) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            ofj ofjVar = al6.h;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            b = 1;
            vlfVar.I(apyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            vlfVar.I(new apy(str2), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ar(b, i, str, str2);
        }
    }

    public static final void h(kkp kkpVar, boolean z, Function1 function1, Function1 function2, Function0 function0, Function2 function3, o7l o7lVar, rk5 rk5Var, int i) {
        kkpVar.getClass();
        function1.getClass();
        function2.getClass();
        function0.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-432002305);
        int i2 = i | (wceVar.h(kkpVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            vlf.u.y(dpy.f(kkpVar.a), ut3.J0(l7l.b, 0.0f, 48.0f, 0.0f, 12.0f, 5), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            tfg tfgVar = kkpVar.b;
            j3b j3bVar = new j3b(new bpy(R.string.see_all_trails_button_text), function0);
            if (!kkpVar.c || !z) {
                j3bVar = null;
            }
            wceVar = wceVar;
            q3b.b(tfgVar, function2, null, function1, function3, false, j3bVar, wceVar, ((i2 >> 6) & SyslogConstants.LOG_ALERT) | ((i2 << 3) & 7168) | ((i2 >> 3) & 57344), 36);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2((Object) kkpVar, z, (Object) function1, (b4e) function2, (b4e) function0, (b4e) function3, o7lVar, i, (byte) 7);
        }
    }

    public static final void i(o4q o4qVar, boolean z, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        Function0 function3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1811754056);
        int i2 = i | (wceVar.h(o4qVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192) | 196608;
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarC = androidx.compose.foundation.b.c(phw.e(l7lVar, 1.0f), false, null, null, function0, 15);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            String str = o4qVar.c;
            String str2 = o4qVar.b;
            qw2 qw2Var = qw2.Large;
            qw2 qw2Var2 = qw2.Medium;
            qw2Var2.getClass();
            o7l o7lVarN = phw.n(l7lVar, qw2Var2.m634getImageSizeD9Ej5fM());
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            mx8 mx8Var = zfx.a;
            o7lVar2 = l7lVar;
            cm60.b(new sw2(str), str2, qw2Var, uq50.m(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), qw2Var2.m633getBorderStrokeD9Ej5fM(), py8.d.d(wceVar), owtVar), function0, false, wceVar, ((i2 << 6) & 57344) | 384, 32);
            e78.d(wceVar, phw.n(o7lVar2, y29.E));
            jy9 jy9Var = al6.f;
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(jy9Var, jy9.o, wceVar, 6);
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
            vlf vlfVar = vlf.u;
            String str3 = o4qVar.b;
            vlfVar.I(yjx.g(str3, str3), null, null, n29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            vlfVar.I(new bpy(R.string.tagalong_drawer_pet), null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            wceVar = wceVar;
            wceVar.w(true);
            if (z) {
                function3 = function2;
                thj.i(yjx.h(-1681147790, R.string.tagalong_drawer_cta_remove, wceVar), function3, null, wceVar, (i2 >> 9) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else {
                function3 = function2;
                thj.i(yjx.h(-1681019016, R.string.tagalong_drawer_cta_add, wceVar), function1, null, wceVar, (i2 >> 6) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            function3 = function2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0((Object) o4qVar, z, function0, function1, function3, (Object) o7lVar2, i, (byte) 6);
        }
    }

    public static final void j(List list, Set set, Function1 function1, Function1 function2, Function1 function3, Function0 function0, Function0 function4, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        Object gkVar;
        uvh uvhVar;
        list.getClass();
        set.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function0.getClass();
        function4.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2138542369);
        int i2 = i | (wceVar2.h(list) ? 4 : 2) | (wceVar2.h(set) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function2) ? 2048 : 1024) | (wceVar2.j(function3) ? 16384 : 8192) | (wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(o7lVar) ? 8388608 : 4194304);
        if (wceVar2.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarE2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            String strD0 = uq50.d0(wceVar2, R.string.tagalong_pet_form_back_content_description);
            String strD1 = uq50.d0(wceVar2, R.string.tagalong_pet_form_back_content_description);
            ka3 ka3Var = jy9.f;
            fk3 fk3Var = fk3.a;
            vlfVar.r(bx8Var, strD0, strD1, fk3Var.a(l7lVar, ka3Var), false, null, null, null, function4, wceVar2, (i2 << 6) & 234881024, 240);
            vlf vlfVar2 = vlf.u;
            bpy bpyVar = new bpy(R.string.tagalong_pet_form_title);
            riy riyVar = riy.Size200;
            mx8 mx8Var2 = zfx.a;
            vlfVar2.y(bpyVar, fk3Var.a(l7lVar, jy9.g), null, n29.d, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 996);
            wceVar = wceVar2;
            wceVar.w(true);
            float f = y29.G;
            e78.d(wceVar, phw.n(l7lVar, f));
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            uvh uvhVar2 = new uvh(1.0f, true);
            boolean z = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 14) == 4) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                uvhVar = uvhVar2;
                gkVar = new gk(list, set, function1, function2, function3, HttpConstants.CR);
                wceVar.R0(gkVar);
            } else {
                gkVar = objO0;
                uvhVar = uvhVar2;
            }
            p45.d(uvhVar, null, null, j42Var, null, null, false, null, (Function1) gkVar, wceVar, 0, 494);
            e78.d(wceVar, phw.n(l7lVar, y29.E));
            jy9 jy9Var = jy9.r;
            bpy bpyVar2 = new bpy(R.string.tagalong_pet_picker_add_new);
            o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            jy9Var.y(bpyVar2, null, function0, ut3.J0(o7lVarE3, 0.0f, 0.0f, 0.0f, y29.C, 7), null, false, false, null, null, 0, 0, wceVar, ((i2 >> 9) & 896) | 48, 4080);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ff(list, set, function1, function2, function3, function0, function4, o7lVar, i, (byte) 6);
        }
    }

    public static final void k(final foq foqVar, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, o7l o7lVar, Function1 function6, Function0 function7, Function0 function8, Function1 function9, Function1 function10, Function1 function11, Function2 function12, Function1 function13, Function1 function14, rk5 rk5Var, final int i, final int i2, final int i3) {
        o7l o7lVar2;
        int i4;
        Function1 function15;
        int i5;
        Function0 function16;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        final Function1 function17;
        final Function1 function18;
        final Function2 function19;
        final Function1 function20;
        final Function1 function21;
        final o7l o7lVar3;
        final Function1 function22;
        final Function0 function23;
        final Function1 function24;
        final Function0 function25;
        int i13;
        Function1 function26;
        int i14;
        Function0 function27;
        Function1 function28;
        int i15;
        Function1 function29;
        Function1 function30;
        Function2 function31;
        Function1 function32;
        Function1 function33;
        Function1 function34;
        Function1 function35;
        Function1 function36;
        foqVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1623030631);
        int i16 = i | (wceVar.h(foqVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : 65536) | (wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        int i17 = i3 & 128;
        if (i17 != 0) {
            i4 = i16 | 12582912;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i16 | (wceVar.h(o7lVar2) ? 8388608 : 4194304);
        }
        int i18 = i3 & 256;
        if (i18 != 0) {
            i5 = i4 | 100663296;
            function15 = function6;
        } else {
            function15 = function6;
            i5 = i4 | (wceVar.j(function15) ? 67108864 : 33554432);
        }
        int i19 = i3 & 512;
        if (i19 != 0) {
            i5 |= 805306368;
            function16 = function7;
        } else {
            function16 = function7;
            if ((i & 805306368) == 0) {
                i5 |= wceVar.j(function16) ? 536870912 : 268435456;
            }
        }
        int i20 = i3 & 1024;
        if (i20 != 0) {
            i6 = 6;
        } else if ((i2 & 6) == 0) {
            i6 = i2 | (wceVar.j(function8) ? 4 : 2);
        } else {
            i6 = i2;
        }
        int i21 = i3 & 2048;
        if (i21 != 0) {
            i7 = i6 | 48;
        } else {
            i7 = i6 | (wceVar.j(function9) ? 32 : 16);
        }
        int i22 = i7;
        int i23 = i3 & 4096;
        if (i23 != 0) {
            i8 = i22 | 384;
        } else {
            i8 = i22 | (wceVar.j(function10) ? 256 : 128);
        }
        int i24 = i3 & 8192;
        if (i24 != 0) {
            i9 = i8 | 3072;
        } else {
            i9 = i8 | (wceVar.j(function11) ? 2048 : 1024);
        }
        int i25 = i3 & 16384;
        if (i25 != 0) {
            i10 = i9 | 24576;
        } else {
            i10 = i9 | (wceVar.j(function12) ? 16384 : 8192);
        }
        int i26 = i3 & 32768;
        if (i26 != 0) {
            i11 = i10 | 196608;
        } else {
            i11 = i10 | (wceVar.j(function13) ? 131072 : 65536);
        }
        int i27 = i3 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i27 != 0) {
            i12 = i11 | 1572864;
        } else {
            i12 = i11 | (wceVar.j(function14) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        int i28 = i12 | 12582912;
        if (wceVar.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (4793491 & i28) == 4793490) ? false : true)) {
            if (i17 != 0) {
                o7lVar2 = l7l.b;
            }
            pk5 pk5Var = qk5.a;
            if (i18 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new v3q((byte) 17);
                    wceVar.R0(objO0);
                }
                function26 = (Function1) objO0;
                i13 = i25;
            } else {
                i13 = i25;
                function26 = function15;
            }
            if (i19 != 0) {
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new ryp(HttpConstants.CR);
                    wceVar.R0(objO1);
                }
                function16 = (Function0) objO1;
            }
            Function0 function37 = function16;
            if (i20 != 0) {
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new ryp((byte) 14);
                    wceVar.R0(objO2);
                }
                function27 = (Function0) objO2;
                i14 = i23;
            } else {
                i14 = i23;
                function27 = function8;
            }
            if (i21 != 0) {
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new v3q((byte) 18);
                    wceVar.R0(objO3);
                }
                function28 = (Function1) objO3;
            } else {
                function28 = function9;
            }
            if (i14 != 0) {
                Object objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = new v3q((byte) 19);
                    wceVar.R0(objO4);
                }
                function29 = (Function1) objO4;
                i15 = i27;
            } else {
                i15 = i27;
                function29 = function10;
            }
            if (i24 != 0) {
                Object objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = new v3q((byte) 20);
                    wceVar.R0(objO5);
                }
                function30 = (Function1) objO5;
            } else {
                i13 = i13;
                function30 = function11;
            }
            if (i13 != 0) {
                Object objO6 = wceVar.o0();
                if (objO6 == pk5Var) {
                    objO6 = new wwp((byte) 12);
                    wceVar.R0(objO6);
                }
                function31 = (Function2) objO6;
            } else {
                function31 = function12;
            }
            if (i26 != 0) {
                Object objO7 = wceVar.o0();
                if (objO7 == pk5Var) {
                    objO7 = new v3q((byte) 15);
                    wceVar.R0(objO7);
                }
                function32 = (Function1) objO7;
            } else {
                function32 = function13;
            }
            if (i15 != 0) {
                Object objO8 = wceVar.o0();
                if (objO8 == pk5Var) {
                    objO8 = new v3q((byte) 16);
                    wceVar.R0(objO8);
                }
                function33 = (Function1) objO8;
            } else {
                function33 = function14;
            }
            o7l o7lVar4 = o7lVar2;
            o7l o7lVarJ0 = ut3.J0(o7lVar4, 0.0f, 8.0f, 0.0f, 0.0f, 13);
            Function1 function38 = function32;
            boolean z = ((i28 & 57344) == 16384) | ((1879048192 & i5) == 536870912) | ((i5 & 14) == 4) | ((i5 & 458752) == 131072) | ((i28 & 14) == 4) | ((i5 & SyslogConstants.LOG_ALERT) == 32) | ((i5 & 896) == 256) | ((i28 & 896) == 256) | ((i5 & 3670016) == 1048576) | ((i28 & 458752) == 131072) | ((i5 & 7168) == 2048) | ((234881024 & i5) == 67108864) | ((i28 & 3670016) == 1048576) | ((i28 & SyslogConstants.LOG_ALERT) == 32) | ((i28 & 7168) == 2048) | ((i5 & 57344) == 16384);
            Object objO9 = wceVar.o0();
            if (z || objO9 == pk5Var) {
                function34 = function38;
                function35 = function33;
                function36 = function28;
                nsn nsnVar = new nsn(foqVar, function3, function37, function4, function27, function0, function1, function29, function5, function2, function26, function36, function30, function31, function34, function35);
                wceVar.R0(nsnVar);
                objO9 = nsnVar;
            } else {
                function34 = function38;
                function35 = function33;
                function36 = function28;
            }
            p45.d(o7lVarJ0, null, null, null, null, null, false, null, (Function1) objO9, wceVar, 0, 510);
            function25 = function37;
            function23 = function27;
            function18 = function29;
            function22 = function26;
            function17 = function36;
            function24 = function30;
            function19 = function31;
            function20 = function34;
            function21 = function35;
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            function17 = function9;
            function18 = function10;
            function19 = function12;
            function20 = function13;
            function21 = function14;
            o7lVar3 = o7lVar2;
            function22 = function15;
            function23 = function8;
            function24 = function11;
            function25 = function16;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: gnq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    qri.k(foqVar, function0, function1, function2, function3, function4, function5, o7lVar3, function22, function25, function23, function17, function18, function24, function19, function20, function21, (rk5) obj, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(int i, rk5 rk5Var, o7l o7lVar, final Function0 function0, final Function0 function1, final boolean z, final boolean z2) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-772454272);
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.i(z2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z3 = z || z2;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new z9((byte) 6);
                wceVar.R0(objO0);
            }
            ipa ipaVarP = bpa.p(1, (Function1) objO0);
            gh5 gh5VarK = szr.K(-1337180328, wceVar, new y3e() { // from class: b3s
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean z4;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((od1) obj).getClass();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        mx8 mx8Var = zfx.a;
                        long jD = py8.d.d(wceVar2);
                        ejs ejsVar = bb20.k;
                        l7l l7lVar = l7l.b;
                        o7l o7lVarN = yg8.n(l7lVar, jD, ejsVar);
                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                        int iHashCode = Long.hashCode(wceVar2.T);
                        q2q q2qVarP = wceVar2.p();
                        o7l o7lVarF = e78.F(wceVar2, o7lVarN);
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
                        j62.i(phw.e(l7lVar, 1.0f), hz8.d.d(wceVar2), 0.0f, wceVar2, 6, 12);
                        zfx.b.getClass();
                        e78.d(wceVar2, phw.n(l7lVar, y29.E));
                        vlf vlfVar = al6.i;
                        o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2);
                        idu iduVarA = hdu.a(vlfVar, jy9.l, wceVar2, 6);
                        int iHashCode2 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP2 = wceVar2.p();
                        o7l o7lVarF2 = e78.F(wceVar2, o7lVarH0);
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, iduVarA, wa1Var);
                        h7z.f(wceVar2, q2qVarP2, wa1Var2);
                        u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                        h7z.f(wceVar2, o7lVarF2, wa1Var4);
                        boolean z5 = z;
                        if (z5) {
                            wceVar2.F0(759174755);
                            if (1.0f <= 0.0d) {
                                emg.a("invalid weight; must be greater than zero");
                            }
                            q2j.u(0, wceVar2, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), function0);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(759358864);
                            wceVar2.w(false);
                        }
                        boolean z6 = z2;
                        if (z5 && z6) {
                            wceVar2.F0(759422011);
                            e78.d(wceVar2, ut3.J0(l7lVar, y29.C, 0.0f, 0.0f, 0.0f, 14));
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(759595952);
                            wceVar2.w(false);
                        }
                        if (z6) {
                            wceVar2.F0(759661827);
                            if (1.0f <= 0.0d) {
                                emg.a("invalid weight; must be greater than zero");
                            }
                            z4 = true;
                            mri.k(0, wceVar2, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), function1);
                            wceVar2.w(false);
                        } else {
                            z4 = true;
                            wceVar2.F0(759845936);
                            wceVar2.w(false);
                        }
                        wceVar2.w(z4);
                        wceVar2.w(z4);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            });
            l7l l7lVar = l7l.b;
            j740.g(z3, l7lVar, ipaVarP, null, null, gh5VarK, wceVar, 197040, 24);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga0(i, o7lVar, function0, function1, z, z2);
        }
    }

    public static final void m(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        ia3 ia3Var = jy9.o;
        chg chgVar = chg.v;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(672131841);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.e(o7lVar2, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 0);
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
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar2);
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
            chgVar.f(phw.n(o7lVar2, 48.0f), wceVar, 6);
            o7l o7lVarB = phd.b(1.0f, ut3.J0(o7lVar2, y29.E, 0.0f, 0.0f, 0.0f, 14), true);
            byte b = 25;
            x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31(b)), ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarB);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            chgVar.p(phw.g(phw.r(o7lVar2, 126.0f), 16.0f), wceVar, 6);
            chgVar.p(phw.g(phw.r(o7lVar2, 164.0f), 16.0f), wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
            o7l o7lVarJ1 = ut3.J0(o7lVar2, 0.0f, y29.G, 0.0f, 0.0f, 13);
            idu iduVarA2 = hdu.a(new j42(y29.A, true, new b31(b)), jy9.l, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarJ1);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            wceVar.F0(-485563869);
            for (int i3 = 0; i3 < 5; i3++) {
                chgVar.p(phw.n(o7lVar2, 24.0f), wceVar, 6);
            }
            wceVar.w(false);
            wceVar.w(true);
            o7l o7lVarJ2 = ut3.J0(o7lVar2, 0.0f, y29.E, 0.0f, 0.0f, 13);
            x05 x05VarA3 = v05.a(new j42(y29.C, true, new b31(b)), ia3Var, wceVar, 0);
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, o7lVarJ2);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, ik5.g);
            h7z.f(wceVar, q2qVarP5, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode5), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF5, ik5.d);
            chgVar.p(phw.g(phw.e(o7lVar2, 1.0f), 16.0f), wceVar, 6);
            o7l o7lVarE = phw.e(o7lVar2, 1.0f);
            zfx.b.getClass();
            chgVar.p(phw.g(ut3.J0(o7lVarE, 0.0f, 0.0f, y29.H, 0.0f, 11), 16.0f), wceVar, 0);
            chgVar.p(phw.g(ut3.J0(phw.e(o7lVar2, 1.0f), 0.0f, 0.0f, y29.I, 0.0f, 11), 16.0f), wceVar, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 27);
        }
    }

    public static final void n(ham hamVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(685733486);
        int i2 = i | (wceVar.h(hamVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarR = ut3.R(phw.e(ut3.G0(yg8.n(o7lVar, vz4.c(py8.d.d(wceVar), 0.5f), pwt.b(16.0f)), 16.0f, 8.0f), 1.0f), null, 3);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarR);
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
            ja3 ja3Var = jy9.m;
            ofj ofjVar = al6.h;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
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
            vlf.u.J(new apy("Trail Session"), null, null, null, viy.Size300, 0, 0, null, null, null, wceVar, 24576, 1006);
            w5x w5xVarB = ub1.b(z ? 180.0f : 0.0f, null, null, wceVar, 0, 30);
            ofj ofjVar2 = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            wceVar = wceVar;
            ofjVar2.o(bx8.u, null, androidx.compose.foundation.b.c(a930.P(l7lVar, ((Number) w5xVarB.getValue()).floatValue()), false, null, null, function0, 15), m8g.Small, l29.d, wceVar, 3120, 0);
            wceVar.w(true);
            if (z) {
                wceVar.F0(517469530);
                jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar, 6, 6);
                wceVar = wceVar;
                if (hamVar instanceof fam) {
                    wceVar.F0(-1507323176);
                    g("Session:", "None", wceVar, 54);
                    wceVar.w(false);
                } else {
                    if (!(hamVar instanceof gam)) {
                        throw yjx.p(wceVar, -1507325091, false);
                    }
                    wceVar.F0(517724412);
                    gam gamVar = (gam) hamVar;
                    g("Trail Id:", gamVar.a, wceVar, 6);
                    g("Progress:", gamVar.b, wceVar, 6);
                    g("Direction:", gamVar.c, wceVar, 6);
                    g("Polyline Index:", gamVar.d, wceVar, 6);
                    g("GPS Accuracy:", gamVar.e, wceVar, 6);
                    wceVar.w(false);
                }
                wceVar.w(false);
            } else {
                wceVar.F0(518099946);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbv((Object) hamVar, z, (Object) function0, (Object) o7lVar, i, (byte) 7);
        }
    }

    public static final void o(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1191989959);
        byte b = 0;
        if (wceVar.t0(i & 1, i != 0)) {
            chg.y.C(new apy("Sized Image Demo"), null, 0.0f, 0.0f, null, null, false, null, iym.k, wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, b);
        }
    }

    public static final b0p p(xun xunVar, yzo yzoVar, h0p h0pVar) {
        return new b0p(xunVar, yzoVar, h0pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(h1x h1xVar, rk5 rk5Var, int i) {
        byte b;
        l7l l7lVar;
        fk3 fk3Var;
        float f;
        boolean z;
        fk3 fk3Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        ka3 ka3Var = jy9.h;
        ka3 ka3Var2 = jy9.f;
        ka3 ka3Var3 = jy9.g;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-904667437);
        int i2 = (wceVar.j(h1xVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            List list = h1xVar.a;
            d1x d1xVar = (d1x) CollectionsKt.W(0, list);
            n6p n6pVar = d1xVar != null ? d1xVar.c : null;
            d1x d1xVar2 = (d1x) CollectionsKt.W(1, list);
            n6p n6pVar2 = d1xVar2 != null ? d1xVar2.c : null;
            d1x d1xVar3 = (d1x) CollectionsKt.W(2, list);
            n6p n6pVar3 = d1xVar3 != null ? d1xVar3.c : null;
            d1x d1xVar4 = (d1x) CollectionsKt.W(3, list);
            n6p n6pVar4 = d1xVar4 != null ? d1xVar4.c : null;
            d1x d1xVar5 = (d1x) CollectionsKt.W(4, list);
            n6p n6pVar5 = d1xVar5 != null ? d1xVar5.c : null;
            d1x d1xVar6 = (d1x) CollectionsKt.W(5, list);
            n6p n6pVar6 = d1xVar6 != null ? d1xVar6.c : null;
            d1x d1xVar7 = (d1x) CollectionsKt.W(6, list);
            n6p n6pVar7 = d1xVar7 != null ? d1xVar7.c : null;
            d1x d1xVar8 = (d1x) CollectionsKt.W(7, list);
            n6p n6pVar8 = d1xVar8 != null ? d1xVar8.c : null;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarQ0 = ln1.q0(phw.d(l7lVar2, 1.0f), 0.0f, 32.0f, 1);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarQ0);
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
            fk3 fk3Var3 = fk3.a;
            if (n6pVar == null) {
                wceVar.F0(-1044358874);
                z = false;
                wceVar.w(false);
                fk3Var = fk3Var3;
                l7lVar = l7lVar2;
                f = 0.0f;
            } else {
                l7lVar = l7lVar2;
                fk3Var = fk3Var3;
                f = 0.0f;
                p9q.n(n6pVar, fk3Var3.a(ln1.p0(a930.P(jwo.d(wceVar, -1142067653, 220, wceVar, l7lVar2), 15.0f), -64.0f, -84.0f), ka3Var2), false, wceVar, 0, 6);
                z = false;
                wceVar.w(false);
            }
            if (n6pVar2 == null) {
                wceVar.F0(-1044195163);
                wceVar.w(z);
                fk3Var2 = fk3Var;
                z2 = z;
            } else {
                o7l o7lVarQ1 = ln1.q0(a930.P(jwo.d(wceVar, -1142062372, 220, wceVar, l7lVar), -15.0f), -44.0f, f, 2);
                fk3Var2 = fk3Var;
                p9q.n(n6pVar2, fk3Var2.a(o7lVarQ1, ka3Var2), false, wceVar, 0, 6);
                z2 = false;
                wceVar.w(false);
            }
            if (n6pVar3 == null) {
                wceVar.F0(-1044030646);
                wceVar.w(z2);
                z3 = z2;
            } else {
                p9q.n(n6pVar3, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -1142057065, 220, wceVar, l7lVar), r5), -28.0f, -84.0f), ka3Var3), false, wceVar, 0, 6);
                z3 = false;
                wceVar.w(false);
            }
            if (n6pVar4 == null) {
                wceVar.F0(-1043870934);
                wceVar.w(z3);
                z4 = z3;
            } else {
                p9q.n(n6pVar4, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -1142051913, 220, wceVar, l7lVar), 15.0f), -32.0f, 40.0f), ka3Var3), false, wceVar, 0, 6);
                z4 = false;
                wceVar.w(false);
            }
            if (n6pVar5 == null) {
                wceVar.F0(-1043711222);
                wceVar.w(z4);
                z5 = z4;
            } else {
                p9q.n(n6pVar5, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -1142046761, 220, wceVar, l7lVar), 15.0f), 20.0f, -108.0f), ka3Var3), false, wceVar, 0, 6);
                z5 = false;
                wceVar.w(false);
            }
            if (n6pVar6 == null) {
                wceVar.F0(-1043551510);
                wceVar.w(z5);
                z6 = z5;
            } else {
                p9q.n(n6pVar6, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -1142041609, 220, wceVar, l7lVar), r5), 44.0f, 12.0f), ka3Var3), false, wceVar, 0, 6);
                z6 = false;
                wceVar.w(false);
            }
            if (n6pVar7 == null) {
                wceVar.F0(-1043391705);
                wceVar.w(z6);
                z7 = z6;
            } else {
                p9q.n(n6pVar7, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -1142036454, 220, wceVar, l7lVar), -15.0f), 56.0f, -48.0f), ka3Var), false, wceVar, 0, 6);
                z7 = false;
                wceVar.w(false);
            }
            if (n6pVar8 == null) {
                wceVar.F0(-1043229017);
                wceVar.w(z7);
                z8 = z7;
            } else {
                p9q.n(n6pVar8, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -1142031206, 220, wceVar, l7lVar), 15.0f), 52.0f, 32.0f), ka3Var), false, wceVar, 0, 6);
                z8 = false;
                wceVar.w(false);
            }
            wceVar.w(true);
            b = z8;
        } else {
            b = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(h1xVar, i, b);
        }
    }

    public static final void r(nnx nnxVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        int i3;
        nnxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(787914542);
        int i4 = (wceVar.h(nnxVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(l7lVar, 96.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            mnx mnxVar = mnx.INSTANCE;
            if (nnxVar.equals(mnxVar)) {
                i2 = 2131232755;
            } else {
                if (!nnxVar.equals(lnx.INSTANCE)) {
                    k530.a();
                    return;
                }
                i2 = 2131232531;
            }
            ka3 ka3Var = jy9.f;
            fk3 fk3Var = fk3.a;
            o7l o7lVarP = a930.P(ln1.p0(fk3Var.a(l7lVar, ka3Var), 7.0f, -3.0f), -15.0f);
            zfx.b.getClass();
            y29 y29Var = y29.a;
            rzi.e(i2, o7lVarP, null, 60.0f, 12.0f, 2.0f, wceVar, 27648, 4);
            if (nnxVar.equals(mnxVar)) {
                i3 = 2131232760;
            } else {
                if (!nnxVar.equals(lnx.INSTANCE)) {
                    k530.a();
                    return;
                }
                i3 = 2131232701;
            }
            rzi.e(i3, ln1.q0(fk3Var.a(l7lVar, jy9.h), 0.0f, 8.0f, 1), null, 60.0f, 12.0f, 2.0f, wceVar, 27648, 4);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(nnxVar, o7lVar, i, HttpConstants.CR);
        }
    }

    public static final void s(int i, int i2, boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i3) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1539671498);
        int i4 = i3 | (wceVar.f(i) ? 4 : 2) | (wceVar.f(i2) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(uvhVarC, 0.0f, 0.0f, y29.C, 0.0f, 11);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            vlfVar.I(new bpy(i), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            vlfVar.I(jwo.g(l7lVar, y29.A, wceVar, i2), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            evg.t.j(z, function1, null, wceVar, (i4 >> 6) & 126, 4);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new izc(i, i2, z, function1, o7lVar2, i3);
        }
    }

    public static final void t(f5w f5wVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        vlf vlfVar = vlf.u;
        g42 g42Var = al6.d;
        f5wVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1335284244);
        int i4 = i | (wceVar.h(f5wVar) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar.h(o7lVar2) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar4 = i5 != 0 ? l7lVar : o7lVar2;
            zfx.b.getClass();
            o7l o7lVarM = uq50.m(phw.e(o7lVar4, 1.0f), 1.0f, hz8.d.d(wceVar), pwt.b(y29.l));
            float f = y29.E;
            o7l o7lVarF0 = ut3.F0(o7lVarM, f);
            x05 x05VarA = v05.a(g42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
            o7l o7lVar5 = o7lVar4;
            cpy cpyVarD = f5wVar.d();
            r29 r29Var = r29.d;
            viy viyVar = viy.Size100;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7);
            l7l l7lVar2 = l7lVar;
            g42 g42Var2 = g42Var;
            float f2 = 1.0f;
            vlfVar.J(cpyVarD, o7lVarJ0, null, r29Var, viyVar, 0, 0, null, null, null, wceVar, 24576, 996);
            wceVar.F0(1346573770);
            int i6 = 0;
            for (Object obj : f5wVar.g().b) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    iz4.p();
                    throw null;
                }
                d5w d5wVar = (d5w) obj;
                o7l o7lVarE = phw.e(l7lVar2, f2);
                m8g m8gVar = bvy.a;
                o7l o7lVarU0 = ut3.u0(phw.b(o7lVarE, 0.0f, 36.0f, 1), czg.Min);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarU0);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar, iduVarA, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                o7l o7lVarC = phw.c(phw.x(l7lVar2, 3), f2);
                g42 g42Var3 = g42Var2;
                x05 x05VarA2 = v05.a(g42Var3, jy9.p, wceVar, 48);
                l7l l7lVar3 = l7lVar2;
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarC);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                v(d5wVar.a, syi.I(f5wVar.i()), wceVar, 0);
                if (i6 != iz4.i(f5wVar.g())) {
                    wceVar.F0(-1484807737);
                    mx8 mx8Var = zfx.a;
                    o29 o29Var = o29.d;
                    l7lVar2 = l7lVar3;
                    u(hzg.i(phw.r(l7lVar2, 2.0f), pwt.a(50)), wceVar, 0);
                    wceVar.w(false);
                } else {
                    l7lVar2 = l7lVar3;
                    wceVar.F0(-1484488685);
                    wceVar.w(false);
                }
                wceVar.w(true);
                zfx.b.getClass();
                e78.d(wceVar, phw.r(l7lVar2, y29.D));
                g42Var2 = g42Var3;
                vlfVar.z(d5wVar.b, uiy.Size200, ut3.H0(phw.v(phw.e(l7lVar2, 1.0f), 3), 0.0f, 6.0f, 1), l29.d, null, 0, 0, null, null, null, wceVar, 432, 2032);
                wceVar.w(true);
                i6 = i7;
                f2 = 1.0f;
            }
            wceVar.w(false);
            wceVar.w(true);
            o7lVar3 = o7lVar5;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 25, i, i2, f5wVar, o7lVar3);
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
    public static final void u(o7l o7lVar, rk5 rk5Var, int i) {
        o29 o29Var = o29.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1739192385);
        int i2 = (wceVar.h(o29Var) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            rj3.a(yg8.n(phw.c(o7lVar, 1.0f), o29Var.a(wceVar, i2 & 14).a, bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i);
        }
    }

    public static final void v(x8g x8gVar, ufx ufxVar, rk5 rk5Var, int i) {
        x8g x8gVar2;
        ufx ufxVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1098081566);
        int i2 = (wceVar.h(x8gVar) ? 4 : 2) | i | (wceVar.h(ufxVar) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            m8g m8gVar = bvy.a;
            o7l o7lVarN = phw.n(l7l.b, 28.0f);
            mok mokVarC = rj3.c(jy9.g, false);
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
            x8gVar2 = x8gVar;
            ufxVar2 = ufxVar;
            ofj.p.h(x8gVar2, null, null, bvy.a, ufxVar2, wceVar, (i2 & 14) | 3120 | ((i2 << 9) & 57344), 4);
            wceVar.w(true);
        } else {
            x8gVar2 = x8gVar;
            ufxVar2 = ufxVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new khh(x8gVar2, ufxVar2, i, b);
        }
    }

    public static final void w(ham hamVar, rk5 rk5Var, int i) {
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1105721159);
        int i2 = (wceVar.h(hamVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.TRUE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(0, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            WeakHashMap weakHashMap = p530.x;
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1222928317, wceVar, new e9f(hamVar, (int) (((i2i) ((e430) wceVar.n(lm5.u))).b() & 4294967295L), wsy.a(wceVar).f.e().b, wsy.a(wceVar).e.e().d, uhlVar, uhlVar2)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(hamVar, i, (byte) 29);
        }
    }

    public static final void x(lnh lnhVar, rk5 rk5Var, int i) {
        int i2;
        lnhVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1584194955);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lnhVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 5;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            int iO = u84.O(48.0f, wceVar);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = pqw.b(new h0x(lnhVar, (byte) 26));
                wceVar.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            Object[] objArr = new Object[0];
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ux00(b);
                wceVar.R0(objO1);
            }
            HashSet hashSet = (HashSet) al6.K0(objArr, null, "Keys.PreloadedParkIds", (Function0) objO1, wceVar, 3072, 2);
            Boolean bool = (Boolean) w5xVar.getValue();
            bool.booleanValue();
            boolean zH = wceVar.h(w5xVar) | wceVar.j(hashSet) | (i3 == 4) | wceVar.f(iO) | wceVar.j(context);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                cxc cxcVar = new cxc(hashSet, lnhVar, w5xVar, iO, context, (Continuation) null);
                wceVar.R0(cxcVar);
                objO2 = cxcVar;
            }
            isg.k(wceVar, bool, (Function2) objO2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dr(lnhVar, i, b);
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
    public static final void y(r5k r5kVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        r5kVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1923119990);
        int i2 = i | (wceVar.j(r5kVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (r5kVar.b) {
            wceVar.F0(1099070773);
            int i3 = tsy.e;
            tsy tsyVarN = shj.N(r5kVar.a);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.nav_unsupported_maptype_title);
            uoy uoyVarE = dpy.e(R.string.nav_unsupported_maptype_description, new bpy(tsyVarN.b));
            bpy bpyVar2 = new bpy(R.string.nav_unsupported_maptype_cta_primary);
            boolean z = (i2 & 896) == 256;
            int i4 = i2 & SyslogConstants.LOG_ALERT;
            boolean z2 = z | (i4 == 32);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new z87(function1, function0, (byte) 16);
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar2, (Function0) objO0);
            bpy bpyVar3 = new bpy(R.string.nav_unsupported_maptype_cta_secondary);
            boolean z3 = i4 == 32;
            Object objO1 = wceVar.o0();
            byte b = 14;
            if (z3 || objO1 == pk5Var) {
                objO1 = new eaw(function0, (byte) 14);
                wceVar.R0(objO1);
            }
            tb60 tb60Var2 = new tb60(bpyVar3, (Function0) objO1);
            bpy bpyVar4 = new bpy(R.string.nav_unsupported_maptype_cta_tertiary);
            boolean zJ = wceVar.j(context);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                objO2 = new zs4(context, b);
                wceVar.R0(objO2);
            }
            ss4Var.a(bpyVar, tb60Var, tb60Var2, null, new tb60(bpyVar4, (Function0) objO2), uoyVarE, null, null, null, null, wceVar, 0, 0, 968);
            wceVar.w(false);
        } else {
            wceVar.F0(1100353708);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(r5kVar, function0, function1, i, (byte) 24);
        }
    }

    public static final void z(or20 or20Var, boolean z, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2073835869);
        int i2 = i | (wceVar.f(or20Var.ordinal()) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192) | 196608;
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            boolean z2 = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((i2 & 57344) == 16384);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                rr20 rr20Var = new rr20(or20Var, z, function0, function1, function2, (byte) 0);
                wceVar.R0(rr20Var);
                objO0 = rr20Var;
            }
            jq6.k(o7lVarE, (Function2) objO0, wceVar, 0, 0);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0((Object) or20Var, z, function0, function1, function2, (Object) o7lVar2, i, (byte) 10);
        }
    }
}
