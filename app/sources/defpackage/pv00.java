package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class pv00 {
    static {
        new dv00("Weekend Getaway", "Yosemite National Park, California", "A relaxing weekend hitting the most iconic waterfall views in the valley.", isg.H(new gv00(1, "Yosemite Valley waterfalls", "Start early to beat the crowds and catch the waterfalls at their most powerful.", isg.G(new uv00(y60.e, "Vernal and Nevada Falls via Mist Trail", "https://www.invalid.local/trail/us/california/vernal-and-nevada-falls-via-mist-trail", "Yosemite National Park, California", 4.8d, sf9.Moderate, "Out & Back", new apy("6.4 mi"), "2,000 ft", new apy("3h 30m"), isg.H("Waterfall", "River"), "https://images.invalid.local/preview.jpg", "An iconic Yosemite hike past two dramatic waterfalls."))), new gv00(2, "Glacier Point sunrise", "A shorter day to recover, capped off with sweeping valley views at sunrise.", isg.H(new uv00[0]))), isg.H("Arrive before 8am to find parking at the trailhead.", "Bring extra water — there's no potable water along the route."));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v8 */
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
    public static final void a(dv00 dv00Var, boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        l7l l7lVar;
        wa1 wa1Var;
        Function0 function2;
        wa1 wa1Var2;
        wa1 wa1Var3;
        ?? r5;
        wa1 wa1Var4;
        qa0 qa0Var;
        ja3 ja3Var;
        wce wceVar2;
        vlf vlfVar;
        wce wceVar3;
        wce wceVar4;
        vlf vlfVar2 = vlf.u;
        dv00Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar5 = (wce) rk5Var;
        wceVar5.H0(667750919);
        int i2 = i | (wceVar5.h(dv00Var) ? 4 : 2) | (wceVar5.i(z) ? 32 : 16) | (wceVar5.j(function0) ? 256 : 128) | (wceVar5.j(function1) ? 2048 : 1024) | (wceVar5.h(o7lVar) ? 16384 : 8192);
        if (wceVar5.t0(i2 & 1, (i2 & 9363) != 9362)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.A, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar5, 0);
            int iHashCode = Long.hashCode(wceVar5.T);
            q2q q2qVarP = wceVar5.p();
            o7l o7lVarF = e78.F(wceVar5, o7lVar);
            jk5.j0.getClass();
            Function0 function3 = ik5.b;
            wceVar5.J0();
            if (wceVar5.S) {
                wceVar5.o(function3);
            } else {
                wceVar5.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar5, x05VarA, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar5, q2qVarP, wa1Var6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar5, numValueOf, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar5, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar5, o7lVarF, wa1Var8);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            ofj ofjVar = al6.h;
            ja3 ja3Var2 = jy9.l;
            idu iduVarA = hdu.a(ofjVar, ja3Var2, wceVar5, 54);
            int iHashCode2 = Long.hashCode(wceVar5.T);
            q2q q2qVarP2 = wceVar5.p();
            o7l o7lVarF2 = e78.F(wceVar5, o7lVarE);
            wceVar5.J0();
            if (wceVar5.S) {
                wceVar5.o(function3);
            } else {
                wceVar5.U0();
            }
            h7z.f(wceVar5, iduVarA, wa1Var5);
            h7z.f(wceVar5, q2qVarP2, wa1Var6);
            u.A(iHashCode2, wceVar5, wa1Var7, wceVar5, qa0Var2);
            uvh uvhVarC = sh5.c(wceVar5, o7lVarF2, wa1Var8, 1.0f, true);
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar5, 0);
            int iHashCode3 = Long.hashCode(wceVar5.T);
            q2q q2qVarP3 = wceVar5.p();
            o7l o7lVarF3 = e78.F(wceVar5, uvhVarC);
            wceVar5.J0();
            if (wceVar5.S) {
                wceVar5.o(function3);
            } else {
                wceVar5.U0();
            }
            h7z.f(wceVar5, x05VarA2, wa1Var5);
            h7z.f(wceVar5, q2qVarP3, wa1Var6);
            u.A(iHashCode3, wceVar5, wa1Var7, wceVar5, qa0Var2);
            h7z.f(wceVar5, o7lVarF3, wa1Var8);
            String str = dv00Var.a;
            if (str == null) {
                wceVar5.F0(749177779);
                wceVar5.w(false);
                wceVar2 = wceVar5;
                r5 = 0;
                wa1Var2 = wa1Var6;
                wa1Var = wa1Var7;
                wa1Var3 = wa1Var8;
                function2 = function3;
                wa1Var4 = wa1Var5;
                qa0Var = qa0Var2;
                ja3Var = ja3Var2;
                l7lVar = l7lVar2;
                vlfVar = vlfVar2;
            } else {
                l7lVar = l7lVar2;
                wa1Var = wa1Var7;
                function2 = function3;
                wa1Var2 = wa1Var6;
                wa1Var3 = wa1Var8;
                r5 = 0;
                wa1Var4 = wa1Var5;
                qa0Var = qa0Var2;
                vlf vlfVar3 = vlfVar2;
                ja3Var = ja3Var2;
                vlfVar3.y(jg3.d(wceVar5, 749177780, str), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.C, 7), null, null, riy.Size400, null, null, 0, 0, null, wceVar5, 24576, 0, 1004);
                wce wceVar6 = wceVar5;
                Unit unit = Unit.a;
                wceVar6.w(false);
                vlfVar = vlfVar3;
                wceVar2 = wceVar6;
            }
            String str2 = dv00Var.b;
            if (str2 == null) {
                wceVar2.F0(749522654);
                wceVar2.w(r5);
                wceVar3 = wceVar2;
            } else {
                wce wceVar7 = wceVar2;
                vlfVar.I(jg3.d(wceVar2, 749522655, str2), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar7, 24576, 0, 998);
                wce wceVar8 = wceVar7;
                Unit unit2 = Unit.a;
                wceVar8.w(r5);
                wceVar3 = wceVar8;
            }
            wceVar3.w(true);
            wceVar3.w(true);
            float f = y29.C;
            idu iduVarA2 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar3, r5);
            int iHashCode4 = Long.hashCode(wceVar3.T);
            q2q q2qVarP4 = wceVar3.p();
            o7l o7lVarF4 = e78.F(wceVar3, l7lVar);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function2);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, iduVarA2, wa1Var4);
            h7z.f(wceVar3, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar3, wa1Var, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF4, wa1Var3);
            wce wceVar9 = wceVar3;
            jy9 jy9Var = jy9.r;
            cpy bpyVar = new bpy(R.string.trip_assistant_result_save_button_label);
            cpy bpyVar2 = new bpy(R.string.trip_assistant_result_save_button_click_label);
            xp3 xp3Var = xp3.SMALL;
            jy9Var.y(bpyVar, bpyVar2, function1, null, xp3Var, !z, false, null, null, 0, 0, wceVar9, ((i2 >> 3) & 896) | 24576, 4040);
            cpy bpyVar3 = new bpy(R.string.trip_assistant_result_share_button_text);
            cpy bpyVar4 = new bpy(R.string.trip_assistant_result_share_button_click_label);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            jy9Var.y(bpyVar3, bpyVar4, function0, null, xp3Var, false, false, null, ex8.u, 0, 0, wceVar9, (i2 & 896) | 24576, 3816);
            wce wceVar10 = wceVar9;
            wceVar10.w(true);
            String str3 = dv00Var.c;
            if (str3 == null) {
                wceVar10.F0(-406996224);
                wceVar10.w(r5);
                wceVar4 = wceVar10;
            } else {
                vlfVar.C(jg3.d(wceVar10, -406996223, str3), tiy.Size100, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), null, null, o29.d, 0, 0, null, wceVar10, 48, 0, 984);
                wce wceVar11 = wceVar10;
                Unit unit3 = Unit.a;
                wceVar11.w(r5);
                wceVar4 = wceVar11;
            }
            wceVar4.w(true);
            wceVar = wceVar4;
        } else {
            wce wceVar12 = wceVar5;
            wceVar12.w0();
            wceVar = wceVar12;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk(dv00Var, z, function0, function1, o7lVar, i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0157  */
    /* JADX WARN: Code duplicated, block: B:104:0x015e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0168  */
    /* JADX WARN: Code duplicated, block: B:107:0x016b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0174  */
    /* JADX WARN: Code duplicated, block: B:112:0x0177  */
    /* JADX WARN: Code duplicated, block: B:114:0x0181  */
    /* JADX WARN: Code duplicated, block: B:115:0x0184  */
    /* JADX WARN: Code duplicated, block: B:119:0x0190  */
    /* JADX WARN: Code duplicated, block: B:120:0x0193  */
    /* JADX WARN: Code duplicated, block: B:122:0x019d  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:141:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:150:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:152:0x0202  */
    /* JADX WARN: Code duplicated, block: B:156:0x020a  */
    /* JADX WARN: Code duplicated, block: B:157:0x020f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0217  */
    /* JADX WARN: Code duplicated, block: B:163:0x021f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0224  */
    /* JADX WARN: Code duplicated, block: B:167:0x022c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0235  */
    /* JADX WARN: Code duplicated, block: B:172:0x023c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0246  */
    /* JADX WARN: Code duplicated, block: B:175:0x0249  */
    /* JADX WARN: Code duplicated, block: B:179:0x0253  */
    /* JADX WARN: Code duplicated, block: B:180:0x0258  */
    /* JADX WARN: Code duplicated, block: B:182:0x025e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0264  */
    /* JADX WARN: Code duplicated, block: B:185:0x0267  */
    /* JADX WARN: Code duplicated, block: B:189:0x0277  */
    /* JADX WARN: Code duplicated, block: B:195:0x0284  */
    /* JADX WARN: Code duplicated, block: B:198:0x028d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x028f  */
    /* JADX WARN: Code duplicated, block: B:201:0x0294  */
    /* JADX WARN: Code duplicated, block: B:202:0x0298  */
    /* JADX WARN: Code duplicated, block: B:204:0x029b  */
    /* JADX WARN: Code duplicated, block: B:205:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:207:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:208:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:210:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:211:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:214:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:215:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:217:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:218:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:221:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:223:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:225:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:227:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:229:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:231:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:233:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:235:0x0302  */
    /* JADX WARN: Code duplicated, block: B:237:0x0311  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:240:0x0317  */
    /* JADX WARN: Code duplicated, block: B:242:0x031d  */
    /* JADX WARN: Code duplicated, block: B:244:0x0329  */
    /* JADX WARN: Code duplicated, block: B:246:0x032d  */
    /* JADX WARN: Code duplicated, block: B:248:0x0333  */
    /* JADX WARN: Code duplicated, block: B:249:0x0340  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:251:0x0348  */
    /* JADX WARN: Code duplicated, block: B:253:0x034e  */
    /* JADX WARN: Code duplicated, block: B:255:0x0354  */
    /* JADX WARN: Code duplicated, block: B:257:0x0363  */
    /* JADX WARN: Code duplicated, block: B:259:0x0367  */
    /* JADX WARN: Code duplicated, block: B:261:0x036d  */
    /* JADX WARN: Code duplicated, block: B:263:0x0380  */
    /* JADX WARN: Code duplicated, block: B:266:0x0388  */
    /* JADX WARN: Code duplicated, block: B:268:0x038e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:270:0x039b  */
    /* JADX WARN: Code duplicated, block: B:272:0x039f  */
    /* JADX WARN: Code duplicated, block: B:274:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:275:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:277:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:279:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:281:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:283:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:285:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:286:0x03da  */
    /* JADX WARN: Code duplicated, block: B:288:0x03de  */
    /* JADX WARN: Code duplicated, block: B:289:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:291:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:293:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:295:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:297:0x0400  */
    /* JADX WARN: Code duplicated, block: B:298:0x0405  */
    /* JADX WARN: Code duplicated, block: B:301:0x042b  */
    /* JADX WARN: Code duplicated, block: B:303:0x0442  */
    /* JADX WARN: Code duplicated, block: B:305:0x0449  */
    /* JADX WARN: Code duplicated, block: B:307:0x0457  */
    /* JADX WARN: Code duplicated, block: B:308:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:310:0x0533  */
    /* JADX WARN: Code duplicated, block: B:312:0x053c  */
    /* JADX WARN: Code duplicated, block: B:314:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:316:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:319:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:321:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x0103  */
    /* JADX WARN: Code duplicated, block: B:80:0x0108  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:83:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x0128  */
    /* JADX WARN: Code duplicated, block: B:90:0x0132  */
    /* JADX WARN: Code duplicated, block: B:91:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x0141  */
    /* JADX WARN: Code duplicated, block: B:96:0x0146  */
    /* JADX WARN: Code duplicated, block: B:98:0x014e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0151  */
    public static final void b(final tv00 tv00Var, o7l o7lVar, Set set, Map map, vt00 vt00Var, qt00 qt00Var, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, Function1 function7, Function1 function8, Function1 function9, float f, v30 v30Var, Function0 function10, y3e y3eVar, rk5 rk5Var, final int i, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        Set set2;
        int i6;
        int i7;
        int i8;
        Map map2;
        int i9;
        int i10;
        int i11;
        vt00 vt00Var2;
        int i12;
        int i13;
        boolean zJ;
        int i14;
        int i15;
        int i16;
        boolean z3;
        int i17;
        int i18;
        boolean z4;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        int i51;
        int i52;
        int i53;
        int i54;
        int i55;
        int i56;
        int i57;
        int i58;
        boolean z5;
        final Function0 function11;
        final Function0 function12;
        final Function0 function13;
        final Function1 function14;
        final Function1 function15;
        final Function1 function16;
        final float f2;
        final v30 v30Var2;
        final Function0 function17;
        final y3e y3eVar2;
        wce wceVar;
        final Map map3;
        final vt00 vt00Var3;
        final boolean z6;
        final o7l o7lVar3;
        final boolean z7;
        final Set set3;
        final qt00 qt00Var2;
        final Function0 function18;
        final Function0 function19;
        final Function0 function20;
        final Function1 function21;
        f6s f6sVarE;
        Set set4;
        int i59;
        Map map4;
        o7l o7lVar4;
        vt00 vt00Var4;
        qt00 qt00Var3;
        boolean z8;
        boolean z9;
        pk5 pk5Var;
        Function0 function22;
        Function0 function23;
        Function0 function24;
        Function0 function25;
        Function0 function26;
        Function0 function27;
        int i60;
        Function1 function28;
        Function1 function29;
        Function1 function30;
        Function1 function31;
        float f3;
        v30 v30Var3;
        Function0 function32;
        y3e y3eVar3;
        o7l o7lVar5;
        float f4;
        o7l o7lVarJ0;
        int i61;
        Function0 function33;
        boolean z10;
        Object objO0;
        Object objO1;
        Object objO2;
        Object objO3;
        Object objO4;
        Object objO5;
        Object objO6;
        Object objO7;
        Object objO8;
        Object objO9;
        Object objO10;
        tv00Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(725345177);
        if ((i & 6) == 0) {
            i4 = (wceVar2.h(tv00Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i62 = i3 & 2;
        if (i62 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                i7 = i4 | 384;
                set2 = set;
            } else {
                set2 = set;
                if (wceVar2.h(set2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i7 = i4 | i6;
            }
            i8 = i3 & 8;
            if (i8 != 0) {
                i10 = i7 | 3072;
                map2 = map;
            } else {
                map2 = map;
                if (wceVar2.h(map2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i10 = i7 | i9;
            }
            i11 = i3 & 16;
            if (i11 != 0) {
                if ((i & 24576) == 0) {
                    vt00Var2 = vt00Var;
                    if (wceVar2.h(vt00Var2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i10 |= i12;
                }
                i13 = i3 & 32;
                if (i13 != 0) {
                    i15 = i10 | 196608;
                } else {
                    if ((i & 262144) == 0) {
                        zJ = wceVar2.h(qt00Var);
                    } else {
                        zJ = wceVar2.j(qt00Var);
                    }
                    if (zJ) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i15 = i10 | i14;
                }
                i16 = i3 & 64;
                if (i16 != 0) {
                    i15 |= 1572864;
                    z3 = z;
                } else {
                    z3 = z;
                    if ((i & 1572864) == 0) {
                        if (wceVar2.i(z3)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i15 |= i17;
                    }
                }
                i18 = i3 & 128;
                if (i18 != 0) {
                    i20 = i15 | 12582912;
                    z4 = z2;
                } else {
                    z4 = z2;
                    if (wceVar2.i(z4)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i20 = i15 | i19;
                }
                i21 = i3 & 256;
                if (i21 != 0) {
                    i23 = i20 | 100663296;
                } else {
                    if (wceVar2.j(function0)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i23 = i20 | i22;
                }
                i24 = i3 & 512;
                if (i24 != 0) {
                    i26 = i23 | 805306368;
                } else {
                    if (wceVar2.j(function1)) {
                        i25 = 536870912;
                    } else {
                        i25 = 268435456;
                    }
                    i26 = i23 | i25;
                }
                i27 = i3 & 1024;
                if (i27 != 0) {
                    i28 = 6;
                } else if (wceVar2.j(function2)) {
                    i28 = 4;
                } else {
                    i28 = 2;
                }
                i29 = i3 & 2048;
                if (i29 != 0) {
                    i31 = i28 | 48;
                } else {
                    if (wceVar2.j(function3)) {
                        i30 = 32;
                    } else {
                        i30 = 16;
                    }
                    i31 = i28 | i30;
                }
                i32 = i31;
                i33 = i3 & 4096;
                if (i33 != 0) {
                    i35 = i32 | 384;
                } else {
                    if (wceVar2.j(function4)) {
                        i34 = 256;
                    } else {
                        i34 = 128;
                    }
                    i35 = i32 | i34;
                }
                i36 = i3 & 8192;
                if (i36 != 0) {
                    i37 = i35 | 3072;
                } else {
                    i37 = i35 | (wceVar2.j(function5) ? 2048 : 1024);
                }
                i38 = i3 & 16384;
                if (i38 != 0) {
                    i39 = i37 | 24576;
                } else {
                    i39 = i37 | (wceVar2.j(function6) ? 16384 : 8192);
                }
                i40 = i3 & 32768;
                if (i40 != 0) {
                    i42 = i39 | 196608;
                } else {
                    if (wceVar2.j(function7)) {
                        i41 = 131072;
                    } else {
                        i41 = 65536;
                    }
                    i42 = i39 | i41;
                }
                i43 = i3 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                if (i43 != 0) {
                    i45 = i42 | 1572864;
                } else {
                    if (wceVar2.j(function8)) {
                        i44 = 1048576;
                    } else {
                        i44 = 524288;
                    }
                    i45 = i42 | i44;
                }
                i46 = i3 & 131072;
                if (i46 != 0) {
                    i47 = i45 | 12582912;
                } else {
                    i47 = i45 | (wceVar2.j(function9) ? 8388608 : 4194304);
                }
                i48 = i3 & 262144;
                if (i48 != 0) {
                    i49 = i47 | 100663296;
                } else {
                    i49 = i47 | (wceVar2.e(f) ? 67108864 : 33554432);
                }
                i50 = i3 & 524288;
                if (i50 != 0) {
                    i51 = i49 | 805306368;
                } else {
                    i51 = i49 | (wceVar2.h(v30Var) ? 536870912 : 268435456);
                }
                i52 = i51;
                i53 = i3 & ByteChannelKt.CHANNEL_MAX_SIZE;
                if (i53 != 0) {
                    i55 = i2 | 6;
                } else {
                    if (wceVar2.j(function10)) {
                        i54 = 4;
                    } else {
                        i54 = 2;
                    }
                    i55 = i2 | i54;
                }
                i56 = i3 & 2097152;
                if (i56 != 0) {
                    i55 |= 48;
                } else if ((i2 & 48) == 0) {
                    if (wceVar2.j(y3eVar)) {
                        i57 = 32;
                    } else {
                        i57 = 16;
                    }
                    i55 |= i57;
                }
                i58 = i26;
                if ((i26 & 306783379) != 306783378 && (i52 & 306783379) == 306783378 && (i55 & 19) == 18) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i58 & 1, z5)) {
                    if (i62 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i5 != 0) {
                        set4 = jaa.b;
                    } else {
                        set4 = set2;
                    }
                    if (i8 != 0) {
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        map4 = aaaVar;
                        i59 = i21;
                    } else {
                        i59 = i21;
                        map4 = map2;
                    }
                    if (i11 != 0) {
                        o7l o7lVar6 = o7lVar2;
                        vt00Var4 = tt00.a;
                        o7lVar4 = o7lVar6;
                    } else {
                        o7lVar4 = o7lVar2;
                        vt00Var4 = vt00Var2;
                    }
                    if (i13 != 0) {
                        qt00Var3 = pt00.b;
                    } else {
                        qt00Var3 = qt00Var;
                    }
                    if (i16 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i18 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    pk5Var = qk5.a;
                    if (i59 != 0) {
                        objO10 = wceVar2.o0();
                        if (objO10 == pk5Var) {
                            objO10 = new wi00((byte) 20);
                            wceVar2.R0(objO10);
                        }
                        function22 = (Function0) objO10;
                    } else {
                        function22 = function0;
                    }
                    if (i24 != 0) {
                        objO9 = wceVar2.o0();
                        if (objO9 == pk5Var) {
                            objO9 = new wi00((byte) 22);
                            wceVar2.R0(objO9);
                        }
                        function23 = (Function0) objO9;
                    } else {
                        function23 = function1;
                    }
                    if (i27 != 0) {
                        objO8 = wceVar2.o0();
                        if (objO8 == pk5Var) {
                            objO8 = new wi00((byte) 23);
                            wceVar2.R0(objO8);
                        }
                        function24 = (Function0) objO8;
                    } else {
                        function24 = function2;
                    }
                    if (i29 != 0) {
                        objO7 = wceVar2.o0();
                        if (objO7 == pk5Var) {
                            objO7 = new wi00((byte) 24);
                            wceVar2.R0(objO7);
                        }
                        function25 = (Function0) objO7;
                    } else {
                        function25 = function3;
                    }
                    if (i33 != 0) {
                        objO6 = wceVar2.o0();
                        if (objO6 == pk5Var) {
                            objO6 = new wi00((byte) 25);
                            wceVar2.R0(objO6);
                        }
                        function26 = (Function0) objO6;
                    } else {
                        function26 = function4;
                    }
                    if (i36 != 0) {
                        objO5 = wceVar2.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new wi00((byte) 26);
                            wceVar2.R0(objO5);
                        }
                        function27 = (Function0) objO5;
                    } else {
                        function27 = function5;
                    }
                    if (i38 != 0) {
                        objO4 = wceVar2.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new gl00((byte) 18);
                            wceVar2.R0(objO4);
                        }
                        function28 = (Function1) objO4;
                        i60 = i53;
                    } else {
                        i60 = i53;
                        function28 = function6;
                    }
                    if (i40 != 0) {
                        objO3 = wceVar2.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new gl00((byte) 15);
                            wceVar2.R0(objO3);
                        }
                        function29 = (Function1) objO3;
                    } else {
                        function29 = function7;
                    }
                    if (i43 != 0) {
                        objO2 = wceVar2.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new gl00((byte) 16);
                            wceVar2.R0(objO2);
                        }
                        function30 = (Function1) objO2;
                    } else {
                        function30 = function8;
                    }
                    if (i46 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new gl00((byte) 17);
                            wceVar2.R0(objO1);
                        }
                        function31 = (Function1) objO1;
                    } else {
                        function31 = function9;
                    }
                    if (i48 != 0) {
                        f3 = 0.0f;
                    } else {
                        f3 = f;
                    }
                    if (i50 != 0) {
                        v30Var3 = null;
                    } else {
                        v30Var3 = v30Var;
                    }
                    if (i60 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new wi00((byte) 21);
                            wceVar2.R0(objO0);
                        }
                        function32 = (Function0) objO0;
                    } else {
                        function32 = function10;
                    }
                    if (i56 != 0) {
                        y3eVar3 = cb60.f;
                    } else {
                        y3eVar3 = y3eVar;
                    }
                    o7lVar5 = o7lVar4;
                    f4 = f3;
                    o7lVarJ0 = ut3.J0(o7lVar5, 0.0f, f4, 0.0f, 0.0f, 13);
                    i61 = i55;
                    if (tv00Var.equals(rv00.a)) {
                        wceVar2.F0(1272057276);
                        jv00.a((i58 >> 24) & SyslogConstants.LOG_ALERT, 0, wceVar2, o7lVarJ0, function23);
                        wceVar2.w(false);
                        function23 = function23;
                    } else {
                        if (tv00Var instanceof sv00) {
                            wceVar2.F0(1272065743);
                            if (z9) {
                                wceVar2.F0(779334820);
                                sv00 sv00Var = (sv00) tv00Var;
                                dv00 dv00Var = sv00Var.a;
                                oiu oiuVar = sv00Var.b;
                                boolean z11 = sv00Var.c;
                                Set set5 = sv00Var.d;
                                int i63 = i58 << 6;
                                int i64 = (i58 & SyslogConstants.LOG_ALERT) | (i63 & 57344) | (i63 & 458752);
                                int i65 = i58 << 9;
                                pgj.w(dv00Var, o7lVar5, oiuVar, z11, set4, map4, set5, vt00Var4, qt00Var3, z8, function22, function25, function26, function27, function28, function29, function30, function31, f4, v30Var3, function32, y3eVar3, wceVar2, i64 | (i65 & 29360128) | (i65 & 234881024) | (i65 & 1879048192), (i52 & 7168) | ((i58 >> 24) & 14) | (i52 & SyslogConstants.LOG_ALERT) | (i52 & 896) | (i52 & 57344) | (i52 & 458752) | (i52 & 3670016) | (i52 & 29360128) | (i52 & 234881024) | (i52 & 1879048192), i61 & 126, 0);
                                wceVar2 = wceVar2;
                                wceVar2.w(false);
                                z10 = false;
                            } else {
                                wceVar2.F0(780655668);
                                sv00 sv00Var2 = (sv00) tv00Var;
                                int i66 = i58 << 3;
                                int i67 = i58 << 6;
                                ghj.E(sv00Var2.a, sv00Var2.b, sv00Var2.c, set4, map4, sv00Var2.d, vt00Var4, qt00Var3, z8, function22, function25, function26, function27, function28, function29, function30, function31, o7lVarJ0, wceVar2, (i66 & 64512) | (i67 & 3670016) | (i67 & 29360128) | (i67 & 234881024) | (i66 & 1879048192), (i52 >> 3) & 4194302);
                                z10 = false;
                                wceVar2.w(false);
                            }
                            wceVar2.w(z10);
                        } else {
                            function23 = function23;
                            if (tv00Var instanceof qv00) {
                                throw yjx.p(wceVar2, 1272058522, false);
                            }
                            Function0 function34 = function24;
                            f6j.i(R.drawable.illustration_denali_tent, yjx.h(781812588, R.string.trip_assistant_result_error_title, wceVar2), new bpy(R.string.trip_assistant_result_error_description), new bpy(R.string.trip_assistant_result_error_retry_button), phw.d(o7lVarJ0, 1.0f), function34, null, 0.0f, wceVar2, (i52 << 15) & 458752, 192);
                            function33 = function34;
                            wceVar2.w(false);
                        }
                        wceVar = wceVar2;
                        o7lVar3 = o7lVar5;
                        set3 = set4;
                        map3 = map4;
                        vt00Var3 = vt00Var4;
                        qt00Var2 = qt00Var3;
                        function11 = function22;
                        function12 = function25;
                        function20 = function27;
                        function21 = function28;
                        function15 = function30;
                        function16 = function31;
                        v30Var2 = v30Var3;
                        function17 = function32;
                        z7 = z9;
                        function18 = function23;
                        function19 = function33;
                        z6 = z8;
                        function13 = function26;
                        function14 = function29;
                        f2 = f4;
                        y3eVar2 = y3eVar3;
                    }
                    function33 = function24;
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar5;
                    set3 = set4;
                    map3 = map4;
                    vt00Var3 = vt00Var4;
                    qt00Var2 = qt00Var3;
                    function11 = function22;
                    function12 = function25;
                    function20 = function27;
                    function21 = function28;
                    function15 = function30;
                    function16 = function31;
                    v30Var2 = v30Var3;
                    function17 = function32;
                    z7 = z9;
                    function18 = function23;
                    function19 = function33;
                    z6 = z8;
                    function13 = function26;
                    function14 = function29;
                    f2 = f4;
                    y3eVar2 = y3eVar3;
                } else {
                    wceVar2.w0();
                    function11 = function0;
                    function12 = function3;
                    function13 = function4;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    f2 = f;
                    v30Var2 = v30Var;
                    function17 = function10;
                    y3eVar2 = y3eVar;
                    wceVar = wceVar2;
                    map3 = map2;
                    vt00Var3 = vt00Var2;
                    z6 = z3;
                    o7lVar3 = o7lVar2;
                    z7 = z4;
                    set3 = set2;
                    qt00Var2 = qt00Var;
                    function18 = function1;
                    function19 = function2;
                    function20 = function5;
                    function21 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ov00
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i | 1);
                            int iI1 = p45.i0(i2);
                            pv00.b(tv00Var, o7lVar3, set3, map3, vt00Var3, qt00Var2, z6, z7, function11, function18, function19, function12, function13, function20, function21, function14, function15, function16, f2, v30Var2, function17, y3eVar2, (rk5) obj, iI0, iI1, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i10 |= 24576;
            vt00Var2 = vt00Var;
            i13 = i3 & 32;
            if (i13 != 0) {
                i15 = i10 | 196608;
            } else {
                if ((i & 262144) == 0) {
                    zJ = wceVar2.h(qt00Var);
                } else {
                    zJ = wceVar2.j(qt00Var);
                }
                if (zJ) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i15 = i10 | i14;
            }
            i16 = i3 & 64;
            if (i16 != 0) {
                i15 |= 1572864;
                z3 = z;
            } else {
                z3 = z;
                if ((i & 1572864) == 0) {
                    if (wceVar2.i(z3)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i15 |= i17;
                }
            }
            i18 = i3 & 128;
            if (i18 != 0) {
                i20 = i15 | 12582912;
                z4 = z2;
            } else {
                z4 = z2;
                if (wceVar2.i(z4)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i20 = i15 | i19;
            }
            i21 = i3 & 256;
            if (i21 != 0) {
                i23 = i20 | 100663296;
            } else {
                if (wceVar2.j(function0)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i23 = i20 | i22;
            }
            i24 = i3 & 512;
            if (i24 != 0) {
                i26 = i23 | 805306368;
            } else {
                if (wceVar2.j(function1)) {
                    i25 = 536870912;
                } else {
                    i25 = 268435456;
                }
                i26 = i23 | i25;
            }
            i27 = i3 & 1024;
            if (i27 != 0) {
                i28 = 6;
            } else if (wceVar2.j(function2)) {
                i28 = 4;
            } else {
                i28 = 2;
            }
            i29 = i3 & 2048;
            if (i29 != 0) {
                i31 = i28 | 48;
            } else {
                if (wceVar2.j(function3)) {
                    i30 = 32;
                } else {
                    i30 = 16;
                }
                i31 = i28 | i30;
            }
            i32 = i31;
            i33 = i3 & 4096;
            if (i33 != 0) {
                i35 = i32 | 384;
            } else {
                if (wceVar2.j(function4)) {
                    i34 = 256;
                } else {
                    i34 = 128;
                }
                i35 = i32 | i34;
            }
            i36 = i3 & 8192;
            if (i36 != 0) {
                i37 = i35 | 3072;
            } else {
                i37 = i35 | (wceVar2.j(function5) ? 2048 : 1024);
            }
            i38 = i3 & 16384;
            if (i38 != 0) {
                i39 = i37 | 24576;
            } else {
                i39 = i37 | (wceVar2.j(function6) ? 16384 : 8192);
            }
            i40 = i3 & 32768;
            if (i40 != 0) {
                i42 = i39 | 196608;
            } else {
                if (wceVar2.j(function7)) {
                    i41 = 131072;
                } else {
                    i41 = 65536;
                }
                i42 = i39 | i41;
            }
            i43 = i3 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            if (i43 != 0) {
                i45 = i42 | 1572864;
            } else {
                if (wceVar2.j(function8)) {
                    i44 = 1048576;
                } else {
                    i44 = 524288;
                }
                i45 = i42 | i44;
            }
            i46 = i3 & 131072;
            if (i46 != 0) {
                i47 = i45 | 12582912;
            } else {
                i47 = i45 | (wceVar2.j(function9) ? 8388608 : 4194304);
            }
            i48 = i3 & 262144;
            if (i48 != 0) {
                i49 = i47 | 100663296;
            } else {
                i49 = i47 | (wceVar2.e(f) ? 67108864 : 33554432);
            }
            i50 = i3 & 524288;
            if (i50 != 0) {
                i51 = i49 | 805306368;
            } else {
                i51 = i49 | (wceVar2.h(v30Var) ? 536870912 : 268435456);
            }
            i52 = i51;
            i53 = i3 & ByteChannelKt.CHANNEL_MAX_SIZE;
            if (i53 != 0) {
                i55 = i2 | 6;
            } else {
                if (wceVar2.j(function10)) {
                    i54 = 4;
                } else {
                    i54 = 2;
                }
                i55 = i2 | i54;
            }
            i56 = i3 & 2097152;
            if (i56 != 0) {
                i55 |= 48;
            } else if ((i2 & 48) == 0) {
                if (wceVar2.j(y3eVar)) {
                    i57 = 32;
                } else {
                    i57 = 16;
                }
                i55 |= i57;
            }
            i58 = i26;
            if ((i26 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i58 & 1, z5)) {
                if (i62 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i5 != 0) {
                    set4 = jaa.b;
                } else {
                    set4 = set2;
                }
                if (i8 != 0) {
                    aaa aaaVar2 = aaa.b;
                    aaaVar2.getClass();
                    map4 = aaaVar2;
                    i59 = i21;
                } else {
                    i59 = i21;
                    map4 = map2;
                }
                if (i11 != 0) {
                    o7l o7lVar7 = o7lVar2;
                    vt00Var4 = tt00.a;
                    o7lVar4 = o7lVar7;
                } else {
                    o7lVar4 = o7lVar2;
                    vt00Var4 = vt00Var2;
                }
                if (i13 != 0) {
                    qt00Var3 = pt00.b;
                } else {
                    qt00Var3 = qt00Var;
                }
                if (i16 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i18 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                pk5Var = qk5.a;
                if (i59 != 0) {
                    objO10 = wceVar2.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new wi00((byte) 20);
                        wceVar2.R0(objO10);
                    }
                    function22 = (Function0) objO10;
                } else {
                    function22 = function0;
                }
                if (i24 != 0) {
                    objO9 = wceVar2.o0();
                    if (objO9 == pk5Var) {
                        objO9 = new wi00((byte) 22);
                        wceVar2.R0(objO9);
                    }
                    function23 = (Function0) objO9;
                } else {
                    function23 = function1;
                }
                if (i27 != 0) {
                    objO8 = wceVar2.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new wi00((byte) 23);
                        wceVar2.R0(objO8);
                    }
                    function24 = (Function0) objO8;
                } else {
                    function24 = function2;
                }
                if (i29 != 0) {
                    objO7 = wceVar2.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new wi00((byte) 24);
                        wceVar2.R0(objO7);
                    }
                    function25 = (Function0) objO7;
                } else {
                    function25 = function3;
                }
                if (i33 != 0) {
                    objO6 = wceVar2.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new wi00((byte) 25);
                        wceVar2.R0(objO6);
                    }
                    function26 = (Function0) objO6;
                } else {
                    function26 = function4;
                }
                if (i36 != 0) {
                    objO5 = wceVar2.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new wi00((byte) 26);
                        wceVar2.R0(objO5);
                    }
                    function27 = (Function0) objO5;
                } else {
                    function27 = function5;
                }
                if (i38 != 0) {
                    objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new gl00((byte) 18);
                        wceVar2.R0(objO4);
                    }
                    function28 = (Function1) objO4;
                    i60 = i53;
                } else {
                    i60 = i53;
                    function28 = function6;
                }
                if (i40 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new gl00((byte) 15);
                        wceVar2.R0(objO3);
                    }
                    function29 = (Function1) objO3;
                } else {
                    function29 = function7;
                }
                if (i43 != 0) {
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new gl00((byte) 16);
                        wceVar2.R0(objO2);
                    }
                    function30 = (Function1) objO2;
                } else {
                    function30 = function8;
                }
                if (i46 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new gl00((byte) 17);
                        wceVar2.R0(objO1);
                    }
                    function31 = (Function1) objO1;
                } else {
                    function31 = function9;
                }
                if (i48 != 0) {
                    f3 = 0.0f;
                } else {
                    f3 = f;
                }
                if (i50 != 0) {
                    v30Var3 = null;
                } else {
                    v30Var3 = v30Var;
                }
                if (i60 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new wi00((byte) 21);
                        wceVar2.R0(objO0);
                    }
                    function32 = (Function0) objO0;
                } else {
                    function32 = function10;
                }
                if (i56 != 0) {
                    y3eVar3 = cb60.f;
                } else {
                    y3eVar3 = y3eVar;
                }
                o7lVar5 = o7lVar4;
                f4 = f3;
                o7lVarJ0 = ut3.J0(o7lVar5, 0.0f, f4, 0.0f, 0.0f, 13);
                i61 = i55;
                if (tv00Var.equals(rv00.a)) {
                    wceVar2.F0(1272057276);
                    jv00.a((i58 >> 24) & SyslogConstants.LOG_ALERT, 0, wceVar2, o7lVarJ0, function23);
                    wceVar2.w(false);
                    function23 = function23;
                } else {
                    if (tv00Var instanceof sv00) {
                        wceVar2.F0(1272065743);
                        if (z9) {
                            wceVar2.F0(779334820);
                            sv00 sv00Var3 = (sv00) tv00Var;
                            dv00 dv00Var2 = sv00Var3.a;
                            oiu oiuVar2 = sv00Var3.b;
                            boolean z12 = sv00Var3.c;
                            Set set6 = sv00Var3.d;
                            int i68 = i58 << 6;
                            int i69 = (i58 & SyslogConstants.LOG_ALERT) | (i68 & 57344) | (i68 & 458752);
                            int i610 = i58 << 9;
                            pgj.w(dv00Var2, o7lVar5, oiuVar2, z12, set4, map4, set6, vt00Var4, qt00Var3, z8, function22, function25, function26, function27, function28, function29, function30, function31, f4, v30Var3, function32, y3eVar3, wceVar2, i69 | (i610 & 29360128) | (i610 & 234881024) | (i610 & 1879048192), (i52 & 7168) | ((i58 >> 24) & 14) | (i52 & SyslogConstants.LOG_ALERT) | (i52 & 896) | (i52 & 57344) | (i52 & 458752) | (i52 & 3670016) | (i52 & 29360128) | (i52 & 234881024) | (i52 & 1879048192), i61 & 126, 0);
                            wceVar2 = wceVar2;
                            wceVar2.w(false);
                            z10 = false;
                        } else {
                            wceVar2.F0(780655668);
                            sv00 sv00Var4 = (sv00) tv00Var;
                            int i611 = i58 << 3;
                            int i612 = i58 << 6;
                            ghj.E(sv00Var4.a, sv00Var4.b, sv00Var4.c, set4, map4, sv00Var4.d, vt00Var4, qt00Var3, z8, function22, function25, function26, function27, function28, function29, function30, function31, o7lVarJ0, wceVar2, (i611 & 64512) | (i612 & 3670016) | (i612 & 29360128) | (i612 & 234881024) | (i611 & 1879048192), (i52 >> 3) & 4194302);
                            z10 = false;
                            wceVar2.w(false);
                        }
                        wceVar2.w(z10);
                    } else {
                        function23 = function23;
                        if (tv00Var instanceof qv00) {
                            throw yjx.p(wceVar2, 1272058522, false);
                        }
                        Function0 function35 = function24;
                        f6j.i(R.drawable.illustration_denali_tent, yjx.h(781812588, R.string.trip_assistant_result_error_title, wceVar2), new bpy(R.string.trip_assistant_result_error_description), new bpy(R.string.trip_assistant_result_error_retry_button), phw.d(o7lVarJ0, 1.0f), function35, null, 0.0f, wceVar2, (i52 << 15) & 458752, 192);
                        function33 = function35;
                        wceVar2.w(false);
                    }
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar5;
                    set3 = set4;
                    map3 = map4;
                    vt00Var3 = vt00Var4;
                    qt00Var2 = qt00Var3;
                    function11 = function22;
                    function12 = function25;
                    function20 = function27;
                    function21 = function28;
                    function15 = function30;
                    function16 = function31;
                    v30Var2 = v30Var3;
                    function17 = function32;
                    z7 = z9;
                    function18 = function23;
                    function19 = function33;
                    z6 = z8;
                    function13 = function26;
                    function14 = function29;
                    f2 = f4;
                    y3eVar2 = y3eVar3;
                }
                function33 = function24;
                wceVar = wceVar2;
                o7lVar3 = o7lVar5;
                set3 = set4;
                map3 = map4;
                vt00Var3 = vt00Var4;
                qt00Var2 = qt00Var3;
                function11 = function22;
                function12 = function25;
                function20 = function27;
                function21 = function28;
                function15 = function30;
                function16 = function31;
                v30Var2 = v30Var3;
                function17 = function32;
                z7 = z9;
                function18 = function23;
                function19 = function33;
                z6 = z8;
                function13 = function26;
                function14 = function29;
                f2 = f4;
                y3eVar2 = y3eVar3;
            } else {
                wceVar2.w0();
                function11 = function0;
                function12 = function3;
                function13 = function4;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                f2 = f;
                v30Var2 = v30Var;
                function17 = function10;
                y3eVar2 = y3eVar;
                wceVar = wceVar2;
                map3 = map2;
                vt00Var3 = vt00Var2;
                z6 = z3;
                o7lVar3 = o7lVar2;
                z7 = z4;
                set3 = set2;
                qt00Var2 = qt00Var;
                function18 = function1;
                function19 = function2;
                function20 = function5;
                function21 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ov00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i | 1);
                        int iI1 = p45.i0(i2);
                        pv00.b(tv00Var, o7lVar3, set3, map3, vt00Var3, qt00Var2, z6, z7, function11, function18, function19, function12, function13, function20, function21, function14, function15, function16, f2, v30Var2, function17, y3eVar2, (rk5) obj, iI0, iI1, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            i7 = i4 | 384;
            set2 = set;
        } else {
            set2 = set;
            if (wceVar2.h(set2)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i7 = i4 | i6;
        }
        i8 = i3 & 8;
        if (i8 != 0) {
            i10 = i7 | 3072;
            map2 = map;
        } else {
            map2 = map;
            if (wceVar2.h(map2)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i10 = i7 | i9;
        }
        i11 = i3 & 16;
        if (i11 != 0) {
            if ((i & 24576) == 0) {
                vt00Var2 = vt00Var;
                if (wceVar2.h(vt00Var2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i10 |= i12;
            }
            i13 = i3 & 32;
            if (i13 != 0) {
                i15 = i10 | 196608;
            } else {
                if ((i & 262144) == 0) {
                    zJ = wceVar2.h(qt00Var);
                } else {
                    zJ = wceVar2.j(qt00Var);
                }
                if (zJ) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i15 = i10 | i14;
            }
            i16 = i3 & 64;
            if (i16 != 0) {
                i15 |= 1572864;
                z3 = z;
            } else {
                z3 = z;
                if ((i & 1572864) == 0) {
                    if (wceVar2.i(z3)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i15 |= i17;
                }
            }
            i18 = i3 & 128;
            if (i18 != 0) {
                i20 = i15 | 12582912;
                z4 = z2;
            } else {
                z4 = z2;
                if (wceVar2.i(z4)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i20 = i15 | i19;
            }
            i21 = i3 & 256;
            if (i21 != 0) {
                i23 = i20 | 100663296;
            } else {
                if (wceVar2.j(function0)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i23 = i20 | i22;
            }
            i24 = i3 & 512;
            if (i24 != 0) {
                i26 = i23 | 805306368;
            } else {
                if (wceVar2.j(function1)) {
                    i25 = 536870912;
                } else {
                    i25 = 268435456;
                }
                i26 = i23 | i25;
            }
            i27 = i3 & 1024;
            if (i27 != 0) {
                i28 = 6;
            } else if (wceVar2.j(function2)) {
                i28 = 4;
            } else {
                i28 = 2;
            }
            i29 = i3 & 2048;
            if (i29 != 0) {
                i31 = i28 | 48;
            } else {
                if (wceVar2.j(function3)) {
                    i30 = 32;
                } else {
                    i30 = 16;
                }
                i31 = i28 | i30;
            }
            i32 = i31;
            i33 = i3 & 4096;
            if (i33 != 0) {
                i35 = i32 | 384;
            } else {
                if (wceVar2.j(function4)) {
                    i34 = 256;
                } else {
                    i34 = 128;
                }
                i35 = i32 | i34;
            }
            i36 = i3 & 8192;
            if (i36 != 0) {
                i37 = i35 | 3072;
            } else {
                i37 = i35 | (wceVar2.j(function5) ? 2048 : 1024);
            }
            i38 = i3 & 16384;
            if (i38 != 0) {
                i39 = i37 | 24576;
            } else {
                i39 = i37 | (wceVar2.j(function6) ? 16384 : 8192);
            }
            i40 = i3 & 32768;
            if (i40 != 0) {
                i42 = i39 | 196608;
            } else {
                if (wceVar2.j(function7)) {
                    i41 = 131072;
                } else {
                    i41 = 65536;
                }
                i42 = i39 | i41;
            }
            i43 = i3 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            if (i43 != 0) {
                i45 = i42 | 1572864;
            } else {
                if (wceVar2.j(function8)) {
                    i44 = 1048576;
                } else {
                    i44 = 524288;
                }
                i45 = i42 | i44;
            }
            i46 = i3 & 131072;
            if (i46 != 0) {
                i47 = i45 | 12582912;
            } else {
                i47 = i45 | (wceVar2.j(function9) ? 8388608 : 4194304);
            }
            i48 = i3 & 262144;
            if (i48 != 0) {
                i49 = i47 | 100663296;
            } else {
                i49 = i47 | (wceVar2.e(f) ? 67108864 : 33554432);
            }
            i50 = i3 & 524288;
            if (i50 != 0) {
                i51 = i49 | 805306368;
            } else {
                i51 = i49 | (wceVar2.h(v30Var) ? 536870912 : 268435456);
            }
            i52 = i51;
            i53 = i3 & ByteChannelKt.CHANNEL_MAX_SIZE;
            if (i53 != 0) {
                i55 = i2 | 6;
            } else {
                if (wceVar2.j(function10)) {
                    i54 = 4;
                } else {
                    i54 = 2;
                }
                i55 = i2 | i54;
            }
            i56 = i3 & 2097152;
            if (i56 != 0) {
                i55 |= 48;
            } else if ((i2 & 48) == 0) {
                if (wceVar2.j(y3eVar)) {
                    i57 = 32;
                } else {
                    i57 = 16;
                }
                i55 |= i57;
            }
            i58 = i26;
            if ((i26 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i58 & 1, z5)) {
                if (i62 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i5 != 0) {
                    set4 = jaa.b;
                } else {
                    set4 = set2;
                }
                if (i8 != 0) {
                    aaa aaaVar3 = aaa.b;
                    aaaVar3.getClass();
                    map4 = aaaVar3;
                    i59 = i21;
                } else {
                    i59 = i21;
                    map4 = map2;
                }
                if (i11 != 0) {
                    o7l o7lVar8 = o7lVar2;
                    vt00Var4 = tt00.a;
                    o7lVar4 = o7lVar8;
                } else {
                    o7lVar4 = o7lVar2;
                    vt00Var4 = vt00Var2;
                }
                if (i13 != 0) {
                    qt00Var3 = pt00.b;
                } else {
                    qt00Var3 = qt00Var;
                }
                if (i16 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i18 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                pk5Var = qk5.a;
                if (i59 != 0) {
                    objO10 = wceVar2.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new wi00((byte) 20);
                        wceVar2.R0(objO10);
                    }
                    function22 = (Function0) objO10;
                } else {
                    function22 = function0;
                }
                if (i24 != 0) {
                    objO9 = wceVar2.o0();
                    if (objO9 == pk5Var) {
                        objO9 = new wi00((byte) 22);
                        wceVar2.R0(objO9);
                    }
                    function23 = (Function0) objO9;
                } else {
                    function23 = function1;
                }
                if (i27 != 0) {
                    objO8 = wceVar2.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new wi00((byte) 23);
                        wceVar2.R0(objO8);
                    }
                    function24 = (Function0) objO8;
                } else {
                    function24 = function2;
                }
                if (i29 != 0) {
                    objO7 = wceVar2.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new wi00((byte) 24);
                        wceVar2.R0(objO7);
                    }
                    function25 = (Function0) objO7;
                } else {
                    function25 = function3;
                }
                if (i33 != 0) {
                    objO6 = wceVar2.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new wi00((byte) 25);
                        wceVar2.R0(objO6);
                    }
                    function26 = (Function0) objO6;
                } else {
                    function26 = function4;
                }
                if (i36 != 0) {
                    objO5 = wceVar2.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new wi00((byte) 26);
                        wceVar2.R0(objO5);
                    }
                    function27 = (Function0) objO5;
                } else {
                    function27 = function5;
                }
                if (i38 != 0) {
                    objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new gl00((byte) 18);
                        wceVar2.R0(objO4);
                    }
                    function28 = (Function1) objO4;
                    i60 = i53;
                } else {
                    i60 = i53;
                    function28 = function6;
                }
                if (i40 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new gl00((byte) 15);
                        wceVar2.R0(objO3);
                    }
                    function29 = (Function1) objO3;
                } else {
                    function29 = function7;
                }
                if (i43 != 0) {
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new gl00((byte) 16);
                        wceVar2.R0(objO2);
                    }
                    function30 = (Function1) objO2;
                } else {
                    function30 = function8;
                }
                if (i46 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new gl00((byte) 17);
                        wceVar2.R0(objO1);
                    }
                    function31 = (Function1) objO1;
                } else {
                    function31 = function9;
                }
                if (i48 != 0) {
                    f3 = 0.0f;
                } else {
                    f3 = f;
                }
                if (i50 != 0) {
                    v30Var3 = null;
                } else {
                    v30Var3 = v30Var;
                }
                if (i60 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new wi00((byte) 21);
                        wceVar2.R0(objO0);
                    }
                    function32 = (Function0) objO0;
                } else {
                    function32 = function10;
                }
                if (i56 != 0) {
                    y3eVar3 = cb60.f;
                } else {
                    y3eVar3 = y3eVar;
                }
                o7lVar5 = o7lVar4;
                f4 = f3;
                o7lVarJ0 = ut3.J0(o7lVar5, 0.0f, f4, 0.0f, 0.0f, 13);
                i61 = i55;
                if (tv00Var.equals(rv00.a)) {
                    wceVar2.F0(1272057276);
                    jv00.a((i58 >> 24) & SyslogConstants.LOG_ALERT, 0, wceVar2, o7lVarJ0, function23);
                    wceVar2.w(false);
                    function23 = function23;
                } else {
                    if (tv00Var instanceof sv00) {
                        wceVar2.F0(1272065743);
                        if (z9) {
                            wceVar2.F0(779334820);
                            sv00 sv00Var5 = (sv00) tv00Var;
                            dv00 dv00Var3 = sv00Var5.a;
                            oiu oiuVar3 = sv00Var5.b;
                            boolean z13 = sv00Var5.c;
                            Set set7 = sv00Var5.d;
                            int i613 = i58 << 6;
                            int i614 = (i58 & SyslogConstants.LOG_ALERT) | (i613 & 57344) | (i613 & 458752);
                            int i615 = i58 << 9;
                            pgj.w(dv00Var3, o7lVar5, oiuVar3, z13, set4, map4, set7, vt00Var4, qt00Var3, z8, function22, function25, function26, function27, function28, function29, function30, function31, f4, v30Var3, function32, y3eVar3, wceVar2, i614 | (i615 & 29360128) | (i615 & 234881024) | (i615 & 1879048192), (i52 & 7168) | ((i58 >> 24) & 14) | (i52 & SyslogConstants.LOG_ALERT) | (i52 & 896) | (i52 & 57344) | (i52 & 458752) | (i52 & 3670016) | (i52 & 29360128) | (i52 & 234881024) | (i52 & 1879048192), i61 & 126, 0);
                            wceVar2 = wceVar2;
                            wceVar2.w(false);
                            z10 = false;
                        } else {
                            wceVar2.F0(780655668);
                            sv00 sv00Var6 = (sv00) tv00Var;
                            int i616 = i58 << 3;
                            int i617 = i58 << 6;
                            ghj.E(sv00Var6.a, sv00Var6.b, sv00Var6.c, set4, map4, sv00Var6.d, vt00Var4, qt00Var3, z8, function22, function25, function26, function27, function28, function29, function30, function31, o7lVarJ0, wceVar2, (i616 & 64512) | (i617 & 3670016) | (i617 & 29360128) | (i617 & 234881024) | (i616 & 1879048192), (i52 >> 3) & 4194302);
                            z10 = false;
                            wceVar2.w(false);
                        }
                        wceVar2.w(z10);
                    } else {
                        function23 = function23;
                        if (tv00Var instanceof qv00) {
                            throw yjx.p(wceVar2, 1272058522, false);
                        }
                        Function0 function36 = function24;
                        f6j.i(R.drawable.illustration_denali_tent, yjx.h(781812588, R.string.trip_assistant_result_error_title, wceVar2), new bpy(R.string.trip_assistant_result_error_description), new bpy(R.string.trip_assistant_result_error_retry_button), phw.d(o7lVarJ0, 1.0f), function36, null, 0.0f, wceVar2, (i52 << 15) & 458752, 192);
                        function33 = function36;
                        wceVar2.w(false);
                    }
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar5;
                    set3 = set4;
                    map3 = map4;
                    vt00Var3 = vt00Var4;
                    qt00Var2 = qt00Var3;
                    function11 = function22;
                    function12 = function25;
                    function20 = function27;
                    function21 = function28;
                    function15 = function30;
                    function16 = function31;
                    v30Var2 = v30Var3;
                    function17 = function32;
                    z7 = z9;
                    function18 = function23;
                    function19 = function33;
                    z6 = z8;
                    function13 = function26;
                    function14 = function29;
                    f2 = f4;
                    y3eVar2 = y3eVar3;
                }
                function33 = function24;
                wceVar = wceVar2;
                o7lVar3 = o7lVar5;
                set3 = set4;
                map3 = map4;
                vt00Var3 = vt00Var4;
                qt00Var2 = qt00Var3;
                function11 = function22;
                function12 = function25;
                function20 = function27;
                function21 = function28;
                function15 = function30;
                function16 = function31;
                v30Var2 = v30Var3;
                function17 = function32;
                z7 = z9;
                function18 = function23;
                function19 = function33;
                z6 = z8;
                function13 = function26;
                function14 = function29;
                f2 = f4;
                y3eVar2 = y3eVar3;
            } else {
                wceVar2.w0();
                function11 = function0;
                function12 = function3;
                function13 = function4;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                f2 = f;
                v30Var2 = v30Var;
                function17 = function10;
                y3eVar2 = y3eVar;
                wceVar = wceVar2;
                map3 = map2;
                vt00Var3 = vt00Var2;
                z6 = z3;
                o7lVar3 = o7lVar2;
                z7 = z4;
                set3 = set2;
                qt00Var2 = qt00Var;
                function18 = function1;
                function19 = function2;
                function20 = function5;
                function21 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ov00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i | 1);
                        int iI1 = p45.i0(i2);
                        pv00.b(tv00Var, o7lVar3, set3, map3, vt00Var3, qt00Var2, z6, z7, function11, function18, function19, function12, function13, function20, function21, function14, function15, function16, f2, v30Var2, function17, y3eVar2, (rk5) obj, iI0, iI1, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i10 |= 24576;
        vt00Var2 = vt00Var;
        i13 = i3 & 32;
        if (i13 != 0) {
            i15 = i10 | 196608;
        } else {
            if ((i & 262144) == 0) {
                zJ = wceVar2.h(qt00Var);
            } else {
                zJ = wceVar2.j(qt00Var);
            }
            if (zJ) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i15 = i10 | i14;
        }
        i16 = i3 & 64;
        if (i16 != 0) {
            i15 |= 1572864;
            z3 = z;
        } else {
            z3 = z;
            if ((i & 1572864) == 0) {
                if (wceVar2.i(z3)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i15 |= i17;
            }
        }
        i18 = i3 & 128;
        if (i18 != 0) {
            i20 = i15 | 12582912;
            z4 = z2;
        } else {
            z4 = z2;
            if (wceVar2.i(z4)) {
                i19 = 8388608;
            } else {
                i19 = 4194304;
            }
            i20 = i15 | i19;
        }
        i21 = i3 & 256;
        if (i21 != 0) {
            i23 = i20 | 100663296;
        } else {
            if (wceVar2.j(function0)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i23 = i20 | i22;
        }
        i24 = i3 & 512;
        if (i24 != 0) {
            i26 = i23 | 805306368;
        } else {
            if (wceVar2.j(function1)) {
                i25 = 536870912;
            } else {
                i25 = 268435456;
            }
            i26 = i23 | i25;
        }
        i27 = i3 & 1024;
        if (i27 != 0) {
            i28 = 6;
        } else if (wceVar2.j(function2)) {
            i28 = 4;
        } else {
            i28 = 2;
        }
        i29 = i3 & 2048;
        if (i29 != 0) {
            i31 = i28 | 48;
        } else {
            if (wceVar2.j(function3)) {
                i30 = 32;
            } else {
                i30 = 16;
            }
            i31 = i28 | i30;
        }
        i32 = i31;
        i33 = i3 & 4096;
        if (i33 != 0) {
            i35 = i32 | 384;
        } else {
            if (wceVar2.j(function4)) {
                i34 = 256;
            } else {
                i34 = 128;
            }
            i35 = i32 | i34;
        }
        i36 = i3 & 8192;
        if (i36 != 0) {
            i37 = i35 | 3072;
        } else {
            i37 = i35 | (wceVar2.j(function5) ? 2048 : 1024);
        }
        i38 = i3 & 16384;
        if (i38 != 0) {
            i39 = i37 | 24576;
        } else {
            i39 = i37 | (wceVar2.j(function6) ? 16384 : 8192);
        }
        i40 = i3 & 32768;
        if (i40 != 0) {
            i42 = i39 | 196608;
        } else {
            if (wceVar2.j(function7)) {
                i41 = 131072;
            } else {
                i41 = 65536;
            }
            i42 = i39 | i41;
        }
        i43 = i3 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i43 != 0) {
            i45 = i42 | 1572864;
        } else {
            if (wceVar2.j(function8)) {
                i44 = 1048576;
            } else {
                i44 = 524288;
            }
            i45 = i42 | i44;
        }
        i46 = i3 & 131072;
        if (i46 != 0) {
            i47 = i45 | 12582912;
        } else {
            i47 = i45 | (wceVar2.j(function9) ? 8388608 : 4194304);
        }
        i48 = i3 & 262144;
        if (i48 != 0) {
            i49 = i47 | 100663296;
        } else {
            i49 = i47 | (wceVar2.e(f) ? 67108864 : 33554432);
        }
        i50 = i3 & 524288;
        if (i50 != 0) {
            i51 = i49 | 805306368;
        } else {
            i51 = i49 | (wceVar2.h(v30Var) ? 536870912 : 268435456);
        }
        i52 = i51;
        i53 = i3 & ByteChannelKt.CHANNEL_MAX_SIZE;
        if (i53 != 0) {
            i55 = i2 | 6;
        } else {
            if (wceVar2.j(function10)) {
                i54 = 4;
            } else {
                i54 = 2;
            }
            i55 = i2 | i54;
        }
        i56 = i3 & 2097152;
        if (i56 != 0) {
            i55 |= 48;
        } else if ((i2 & 48) == 0) {
            if (wceVar2.j(y3eVar)) {
                i57 = 32;
            } else {
                i57 = 16;
            }
            i55 |= i57;
        }
        i58 = i26;
        if ((i26 & 306783379) != 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (wceVar2.t0(i58 & 1, z5)) {
            if (i62 != 0) {
                o7lVar2 = l7l.b;
            }
            if (i5 != 0) {
                set4 = jaa.b;
            } else {
                set4 = set2;
            }
            if (i8 != 0) {
                aaa aaaVar4 = aaa.b;
                aaaVar4.getClass();
                map4 = aaaVar4;
                i59 = i21;
            } else {
                i59 = i21;
                map4 = map2;
            }
            if (i11 != 0) {
                o7l o7lVar9 = o7lVar2;
                vt00Var4 = tt00.a;
                o7lVar4 = o7lVar9;
            } else {
                o7lVar4 = o7lVar2;
                vt00Var4 = vt00Var2;
            }
            if (i13 != 0) {
                qt00Var3 = pt00.b;
            } else {
                qt00Var3 = qt00Var;
            }
            if (i16 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i18 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            pk5Var = qk5.a;
            if (i59 != 0) {
                objO10 = wceVar2.o0();
                if (objO10 == pk5Var) {
                    objO10 = new wi00((byte) 20);
                    wceVar2.R0(objO10);
                }
                function22 = (Function0) objO10;
            } else {
                function22 = function0;
            }
            if (i24 != 0) {
                objO9 = wceVar2.o0();
                if (objO9 == pk5Var) {
                    objO9 = new wi00((byte) 22);
                    wceVar2.R0(objO9);
                }
                function23 = (Function0) objO9;
            } else {
                function23 = function1;
            }
            if (i27 != 0) {
                objO8 = wceVar2.o0();
                if (objO8 == pk5Var) {
                    objO8 = new wi00((byte) 23);
                    wceVar2.R0(objO8);
                }
                function24 = (Function0) objO8;
            } else {
                function24 = function2;
            }
            if (i29 != 0) {
                objO7 = wceVar2.o0();
                if (objO7 == pk5Var) {
                    objO7 = new wi00((byte) 24);
                    wceVar2.R0(objO7);
                }
                function25 = (Function0) objO7;
            } else {
                function25 = function3;
            }
            if (i33 != 0) {
                objO6 = wceVar2.o0();
                if (objO6 == pk5Var) {
                    objO6 = new wi00((byte) 25);
                    wceVar2.R0(objO6);
                }
                function26 = (Function0) objO6;
            } else {
                function26 = function4;
            }
            if (i36 != 0) {
                objO5 = wceVar2.o0();
                if (objO5 == pk5Var) {
                    objO5 = new wi00((byte) 26);
                    wceVar2.R0(objO5);
                }
                function27 = (Function0) objO5;
            } else {
                function27 = function5;
            }
            if (i38 != 0) {
                objO4 = wceVar2.o0();
                if (objO4 == pk5Var) {
                    objO4 = new gl00((byte) 18);
                    wceVar2.R0(objO4);
                }
                function28 = (Function1) objO4;
                i60 = i53;
            } else {
                i60 = i53;
                function28 = function6;
            }
            if (i40 != 0) {
                objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = new gl00((byte) 15);
                    wceVar2.R0(objO3);
                }
                function29 = (Function1) objO3;
            } else {
                function29 = function7;
            }
            if (i43 != 0) {
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = new gl00((byte) 16);
                    wceVar2.R0(objO2);
                }
                function30 = (Function1) objO2;
            } else {
                function30 = function8;
            }
            if (i46 != 0) {
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new gl00((byte) 17);
                    wceVar2.R0(objO1);
                }
                function31 = (Function1) objO1;
            } else {
                function31 = function9;
            }
            if (i48 != 0) {
                f3 = 0.0f;
            } else {
                f3 = f;
            }
            if (i50 != 0) {
                v30Var3 = null;
            } else {
                v30Var3 = v30Var;
            }
            if (i60 != 0) {
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new wi00((byte) 21);
                    wceVar2.R0(objO0);
                }
                function32 = (Function0) objO0;
            } else {
                function32 = function10;
            }
            if (i56 != 0) {
                y3eVar3 = cb60.f;
            } else {
                y3eVar3 = y3eVar;
            }
            o7lVar5 = o7lVar4;
            f4 = f3;
            o7lVarJ0 = ut3.J0(o7lVar5, 0.0f, f4, 0.0f, 0.0f, 13);
            i61 = i55;
            if (tv00Var.equals(rv00.a)) {
                wceVar2.F0(1272057276);
                jv00.a((i58 >> 24) & SyslogConstants.LOG_ALERT, 0, wceVar2, o7lVarJ0, function23);
                wceVar2.w(false);
                function23 = function23;
            } else {
                if (tv00Var instanceof sv00) {
                    wceVar2.F0(1272065743);
                    if (z9) {
                        wceVar2.F0(779334820);
                        sv00 sv00Var7 = (sv00) tv00Var;
                        dv00 dv00Var4 = sv00Var7.a;
                        oiu oiuVar4 = sv00Var7.b;
                        boolean z14 = sv00Var7.c;
                        Set set8 = sv00Var7.d;
                        int i618 = i58 << 6;
                        int i619 = (i58 & SyslogConstants.LOG_ALERT) | (i618 & 57344) | (i618 & 458752);
                        int i6110 = i58 << 9;
                        pgj.w(dv00Var4, o7lVar5, oiuVar4, z14, set4, map4, set8, vt00Var4, qt00Var3, z8, function22, function25, function26, function27, function28, function29, function30, function31, f4, v30Var3, function32, y3eVar3, wceVar2, i619 | (i6110 & 29360128) | (i6110 & 234881024) | (i6110 & 1879048192), (i52 & 7168) | ((i58 >> 24) & 14) | (i52 & SyslogConstants.LOG_ALERT) | (i52 & 896) | (i52 & 57344) | (i52 & 458752) | (i52 & 3670016) | (i52 & 29360128) | (i52 & 234881024) | (i52 & 1879048192), i61 & 126, 0);
                        wceVar2 = wceVar2;
                        wceVar2.w(false);
                        z10 = false;
                    } else {
                        wceVar2.F0(780655668);
                        sv00 sv00Var8 = (sv00) tv00Var;
                        int i6111 = i58 << 3;
                        int i6112 = i58 << 6;
                        ghj.E(sv00Var8.a, sv00Var8.b, sv00Var8.c, set4, map4, sv00Var8.d, vt00Var4, qt00Var3, z8, function22, function25, function26, function27, function28, function29, function30, function31, o7lVarJ0, wceVar2, (i6111 & 64512) | (i6112 & 3670016) | (i6112 & 29360128) | (i6112 & 234881024) | (i6111 & 1879048192), (i52 >> 3) & 4194302);
                        z10 = false;
                        wceVar2.w(false);
                    }
                    wceVar2.w(z10);
                } else {
                    function23 = function23;
                    if (tv00Var instanceof qv00) {
                        throw yjx.p(wceVar2, 1272058522, false);
                    }
                    Function0 function37 = function24;
                    f6j.i(R.drawable.illustration_denali_tent, yjx.h(781812588, R.string.trip_assistant_result_error_title, wceVar2), new bpy(R.string.trip_assistant_result_error_description), new bpy(R.string.trip_assistant_result_error_retry_button), phw.d(o7lVarJ0, 1.0f), function37, null, 0.0f, wceVar2, (i52 << 15) & 458752, 192);
                    function33 = function37;
                    wceVar2.w(false);
                }
                wceVar = wceVar2;
                o7lVar3 = o7lVar5;
                set3 = set4;
                map3 = map4;
                vt00Var3 = vt00Var4;
                qt00Var2 = qt00Var3;
                function11 = function22;
                function12 = function25;
                function20 = function27;
                function21 = function28;
                function15 = function30;
                function16 = function31;
                v30Var2 = v30Var3;
                function17 = function32;
                z7 = z9;
                function18 = function23;
                function19 = function33;
                z6 = z8;
                function13 = function26;
                function14 = function29;
                f2 = f4;
                y3eVar2 = y3eVar3;
            }
            function33 = function24;
            wceVar = wceVar2;
            o7lVar3 = o7lVar5;
            set3 = set4;
            map3 = map4;
            vt00Var3 = vt00Var4;
            qt00Var2 = qt00Var3;
            function11 = function22;
            function12 = function25;
            function20 = function27;
            function21 = function28;
            function15 = function30;
            function16 = function31;
            v30Var2 = v30Var3;
            function17 = function32;
            z7 = z9;
            function18 = function23;
            function19 = function33;
            z6 = z8;
            function13 = function26;
            function14 = function29;
            f2 = f4;
            y3eVar2 = y3eVar3;
        } else {
            wceVar2.w0();
            function11 = function0;
            function12 = function3;
            function13 = function4;
            function14 = function7;
            function15 = function8;
            function16 = function9;
            f2 = f;
            v30Var2 = v30Var;
            function17 = function10;
            y3eVar2 = y3eVar;
            wceVar = wceVar2;
            map3 = map2;
            vt00Var3 = vt00Var2;
            z6 = z3;
            o7lVar3 = o7lVar2;
            z7 = z4;
            set3 = set2;
            qt00Var2 = qt00Var;
            function18 = function1;
            function19 = function2;
            function20 = function5;
            function21 = function6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ov00
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    pv00.b(tv00Var, o7lVar3, set3, map3, vt00Var3, qt00Var2, z6, z7, function11, function18, function19, function12, function13, function20, function21, function14, function15, function16, f2, v30Var2, function17, y3eVar2, (rk5) obj, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }
}
