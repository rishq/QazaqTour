package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonWriter;
import android.util.Pair;
import com.google.android.gms.auth.blockstore.DeleteBytesRequest;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yg20 implements wao, hh30, iys, kx30, c660, i340, i33, tp40, zsk, zt40, OnCompleteListener, o7o, ko50, hg60, bs60, g750 {
    public final /* synthetic */ byte b;
    public final Object c;

    public yg20(byte b) {
        this.b = b;
        switch (b) {
            case 4:
                this.c = new rd50();
                break;
            default:
                this.c = ByteBuffer.allocate(4);
                break;
        }
    }

    public static yg20 j(String str) {
        return new yg20((TextUtils.isEmpty(str) || str.length() > 1) ? gq60.UNINITIALIZED : zp60.f(str.charAt(0)), (byte) 17);
    }

    @Override // defpackage.hh30
    public /* bridge */ /* synthetic */ Object a() {
        return new yg30((fh30) ((eh30) this.c).a());
    }

    @Override // defpackage.tp40, defpackage.pr50
    /* JADX INFO: renamed from: b */
    public void mo425b() {
        zvz.N("Rejecting reference for JS Engine.");
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.s7)).booleanValue();
        uh40 uh40Var = (uh40) this.c;
        if (zBooleanValue) {
            uh40Var.C("SdkJavascriptFactory.createNewReference.FailureCallback", new IllegalStateException("Unable to create JS engine reference."));
        } else {
            uh40Var.B();
        }
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        sp40 sp40Var;
        switch (this.b) {
            case 5:
                r340 r340Var = (r340) this.c;
                zvz.R("Initialized webview successfully for SDKCore.");
                if (((Boolean) qb40.d.c.a(xa40.q9)).booleanValue()) {
                    p2j.R(r340Var.m, "sgs", new Pair("se", "query_g"), new Pair("ad_format", jo.BANNER.name()), new Pair("rtype", Integer.toString(6)), new Pair("scar", "true"), new Pair("sgi_rn", Integer.toString(r340Var.E.get())));
                    r340Var.D.set(true);
                    return;
                }
                return;
            case 11:
                ((nz40) this.c).f.C0(true);
                return;
            case 13:
                x550 x550Var = (x550) this.c;
                gt40 gt40Var = (gt40) obj;
                b650 b650Var = x550Var.k;
                synchronized (b650Var) {
                    b650Var.k = gt40Var;
                }
                b650 b650Var2 = x550Var.k;
                synchronized (b650Var2) {
                    sp40Var = b650Var2.n;
                }
                lg50 lg50VarR = x550Var.r("Google", true);
                if (lg50VarR != null && sp40Var != null) {
                    sp40Var.a(lg50VarR);
                    return;
                } else {
                    if (sp40Var != null) {
                        sp40Var.cancel(false);
                        return;
                    }
                    return;
                }
            case 14:
                ((gt40) obj).c("sendMessageToNativeJs", (Map) this.c);
                return;
            default:
                ((ds50) this.c).e();
                return;
        }
    }

    @Override // defpackage.wao
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.c)) {
            ((ByteBuffer) this.c).position(0);
            messageDigest.update(((ByteBuffer) this.c).putInt(num.intValue()).array());
        }
    }

    @Override // defpackage.o7o
    public void e() {
        try {
            j370 j370Var = (j370) ((i6g) this.c);
            Parcel parcelE1 = j370Var.E1();
            try {
                j370Var.c.transact(2, parcelE1, null, 1);
            } finally {
                parcelE1.recycle();
            }
        } catch (RemoteException unused) {
        }
    }

    @Override // defpackage.i340
    public void f(byte[] bArr, byte[] bArr2) {
        m340 m340Var = (m340) this.c;
        int i = m340Var.W;
        int i2 = (m340Var.g2 ^ i) ^ m340Var.E;
        m340Var.E = i2;
        int i3 = m340Var.U;
        int i4 = i2 & i3;
        int i5 = ~i3;
        int i6 = m340Var.S0;
        int i7 = m340Var.l1;
        int i8 = i6 & i7;
        int i9 = m340Var.E1;
        int i10 = (((i8 & i9) ^ m340Var.Y0) & (~m340Var.j)) ^ m340Var.m1;
        int i11 = m340Var.l0;
        int i12 = (i ^ (i10 | i11)) ^ m340Var.A;
        m340Var.A = i12;
        int i13 = m340Var.e;
        int i14 = i12 & i13;
        int i15 = i12 ^ i13;
        int i16 = m340Var.I;
        int i17 = i13 | i12;
        int i18 = (~i13) & i12;
        int i19 = i13 | i18;
        int i20 = (~i12) & i13;
        int i21 = i16 | i20;
        int i22 = (~i20) & i13;
        int i23 = i16 | i22;
        int i24 = ((m340Var.Q1 ^ i8) ^ m340Var.S1) ^ m340Var.c1;
        int i25 = m340Var.L0;
        int i26 = m340Var.l ^ ((~i25) & i8);
        int i27 = (((((~i26) & i9) ^ m340Var.b2) ^ m340Var.T0) ^ m340Var.m0) ^ m340Var.m;
        m340Var.m = i27;
        int i28 = (i24 ^ ((i26 ^ m340Var.V1) | i11)) ^ m340Var.O;
        m340Var.O = i28;
        int i29 = m340Var.F1;
        int i30 = i29 & i28;
        int i31 = ~i28;
        int i32 = i29 & i31;
        int i33 = (m340Var.v0 ^ m340Var.X1) ^ m340Var.B;
        int i34 = m340Var.g;
        int i35 = m340Var.S;
        int i36 = i35 ^ (i34 | i35);
        int i37 = (m340Var.K0 ^ i36) ^ m340Var.W1;
        int i38 = m340Var.K;
        int i39 = m340Var.x ^ (i33 ^ (i37 & (~i38)));
        int i40 = m340Var.k1;
        int i41 = i39 & i40;
        int i42 = m340Var.F;
        int i43 = i42 ^ i41;
        int i44 = m340Var.j0;
        int i45 = i39 & i44;
        int i46 = m340Var.h;
        int i47 = ~i46;
        int i48 = m340Var.Z0;
        int i49 = i48 ^ ((i44 ^ i45) & i47);
        int i50 = m340Var.p;
        int i51 = i50 | i49;
        int i52 = i39 & i48;
        int i53 = m340Var.i2;
        int i54 = i53 ^ i52;
        int i55 = m340Var.f1;
        int i56 = (i55 ^ (i39 & i55)) ^ i46;
        int i57 = i39 & (~i48);
        int i58 = m340Var.u0;
        int i59 = ((i58 ^ i57) ^ i46) ^ m340Var.J1;
        int i60 = i48 ^ (i39 & (~i42));
        int i61 = i53 ^ (i39 & (~i44));
        int i62 = (i40 ^ (i46 & (m340Var.C ^ (i39 & (~i58))))) ^ m340Var.H1;
        int i63 = m340Var.N;
        int i64 = i62 | i63;
        int i65 = m340Var.D0 ^ (i54 ^ ((i58 ^ i45) & i47));
        int i66 = ~i63;
        int i67 = m340Var.s1 ^ ((i65 & i66) ^ i59);
        m340Var.s1 = i67;
        int i68 = m340Var.e0;
        int i69 = ~i67;
        int i70 = i68 & i69;
        int i71 = m340Var.e1;
        int i72 = i71 & i69;
        int i73 = i68 & i72;
        int i74 = m340Var.s;
        int i75 = i74 & i69;
        int i76 = ~i71;
        int i77 = i67 & i76;
        int i78 = i77 ^ m340Var.q1;
        m340Var.q1 = i78;
        int i79 = i71 ^ (i68 & i77);
        int i80 = m340Var.u;
        int i81 = i67 & i80;
        int i82 = i67 ^ i71;
        int i83 = i82 ^ i68;
        int i84 = i68 & i82;
        int i85 = (~i82) & i68;
        int i86 = i68 & i67;
        int i87 = i71 | i67;
        int i88 = i82 ^ ((~(i87 & i76)) & i68);
        m340Var.w0 = i88;
        int i89 = i67 & i74;
        int i90 = i67 & i71;
        int i91 = ~i90;
        int i92 = i68 & i91;
        int i93 = i71 & i91;
        int i94 = i68 & i90;
        int i95 = i67 ^ i94;
        m340Var.z = i95;
        int i96 = i53 ^ i39;
        int i97 = i96 | i46;
        int i98 = i50 | (i61 ^ (i96 & i47));
        int i99 = m340Var.c0 ^ (((i43 ^ i97) ^ i98) ^ (((i60 ^ ((i55 ^ i57) & i47)) ^ (i50 | ((i48 ^ (i39 & (~i55))) ^ i97))) & i66));
        m340Var.c0 = i99;
        int i100 = i56 ^ i51;
        int i101 = i99 | i2;
        int i102 = i99 & i5;
        int i103 = (((i61 ^ (i57 & i47)) ^ m340Var.L1) ^ i64) ^ m340Var.Y;
        m340Var.Y = i103;
        int i104 = i19 ^ (i103 | i12);
        int i105 = (~i104) & i16;
        int i106 = ~i16;
        int i107 = ~i103;
        int i108 = i18 & i107;
        int i109 = i14 ^ i108;
        int i110 = i103 | i17;
        int i111 = i16 & (i22 ^ i110);
        int i112 = i13 & i107;
        int i113 = (i13 ^ i112) ^ (i16 | i15);
        int i114 = i15 ^ i112;
        int i115 = i17 ^ (i103 | i15);
        int i116 = i103 | i22;
        int i117 = i15 ^ i116;
        int i118 = i103 | i18;
        int i119 = i15 ^ i118;
        int i120 = (i12 ^ i108) & i16;
        int i121 = i14 ^ (i19 & i107);
        int i122 = i12 ^ i116;
        int i123 = i12 ^ i118;
        int i124 = i16 & i123;
        int i125 = i16 | i123;
        int i126 = i18 ^ i110;
        int i127 = i20 ^ ((i19 ^ (i15 & i107)) & i106);
        int i128 = i20 & i107;
        int i129 = (i100 ^ (i63 | ((i52 & i47) ^ m340Var.O1))) ^ m340Var.G;
        m340Var.G = i129;
        int i130 = m340Var.q;
        int i131 = i130 & i129;
        int i132 = i129 & i31;
        int i133 = i29 & i132;
        int i134 = i132 ^ i30;
        int i135 = m340Var.T1;
        int i136 = i135 & i134;
        int i137 = (~i134) & i135;
        int i138 = ~i129;
        int i139 = i130 & i138;
        int i140 = m340Var.i;
        int i141 = i139 & i140;
        int i142 = i129 | i28;
        int i143 = i142 ^ i32;
        int i144 = i135 & i143;
        int i145 = (~i143) & i135;
        int i146 = ~i135;
        int i147 = ~i142;
        int i148 = i135 & i147;
        int i149 = i29 & i142;
        int i150 = i142 ^ i29;
        int i151 = i28 ^ (i29 & i147);
        int i152 = i142 & i31;
        int i153 = i152 ^ i29;
        int i154 = i135 & (~i153);
        int i155 = i135 & i153;
        int i156 = i152 ^ i133;
        int i157 = i156 ^ m340Var.n;
        int i158 = (~(i129 ^ i139)) & i140;
        int i159 = i29 & i28 & i129;
        int i160 = i129 ^ i28;
        int i161 = i29 & (~i160);
        int i162 = (i160 ^ i32) ^ i135;
        int i163 = i160 ^ i30;
        int i164 = i135 & (i142 ^ i161);
        int i165 = i28 & i138;
        int i166 = i135 & (~(i29 & i138));
        int i167 = i140 & i138;
        int i168 = m340Var.i0;
        int i169 = m340Var.a0 & (~(i168 & (~i36)));
        int i170 = (((m340Var.F0 ^ (i36 & i168)) ^ i169) ^ m340Var.U0) ^ m340Var.d;
        m340Var.d = i170;
        int i171 = m340Var.R1;
        int i172 = ~i170;
        int i173 = m340Var.J ^ (i171 & i172);
        int i174 = m340Var.Y1;
        int i175 = (~i173) & i174;
        int i176 = m340Var.M1;
        int i177 = i176 & i172;
        int i178 = m340Var.t;
        int i179 = (i178 ^ i177) & i174;
        int i180 = m340Var.X;
        int i181 = i180 & i170;
        int i182 = ~i6;
        int i183 = i180 & i9 & i170;
        int i184 = i183 & i182;
        m340Var.i0 = i184;
        int i185 = m340Var.t1 ^ (i170 | m340Var.G1);
        int i186 = m340Var.D1 ^ (i170 | m340Var.r);
        int i187 = (~(m340Var.q0 ^ (m340Var.E0 & i172))) & i174;
        int i188 = i9 & i172;
        int i189 = i180 & i188;
        int i190 = i180 & (i170 | i188);
        int i191 = i170 & (~i9);
        int i192 = i6 & (i191 ^ i189);
        int i193 = m340Var.P;
        int i194 = i193 & (i170 ^ i192);
        int i195 = ~i191;
        int i196 = i180 & i195;
        int i197 = i170 & i195;
        int i198 = i180 & (~i197);
        int i199 = i191 ^ i196;
        int i200 = i193 & ((i6 & (~i199)) ^ i199);
        int i201 = i93 ^ i70;
        int i202 = i82 ^ i86;
        int i203 = i193 & (~(i191 ^ m340Var.n0));
        int i204 = m340Var.f0;
        int i205 = i204 & (~((i199 ^ (i191 & i182)) ^ i203));
        int i206 = i9 | i170;
        int i207 = i206 | i6;
        int i208 = (i180 & (~i206)) ^ i9;
        m340Var.g = i208;
        int i209 = i193 & (~(i9 ^ (i208 & i182)));
        int i210 = i197 ^ i181;
        int i211 = i210 ^ i6;
        int i212 = i210 | i6;
        int i213 = i193 & (~((i9 ^ i181) ^ i207));
        int i214 = m340Var.P1 ^ (m340Var.h0 & i172);
        int i215 = i9 ^ i170;
        int i216 = i211 ^ (i193 & (~(i170 ^ (i6 & (i180 & (~i215))))));
        m340Var.p2 = i216;
        int i217 = i204 & (~(i184 ^ (i193 & (i208 ^ (i215 & i182)))));
        int i218 = i215 ^ i198;
        m340Var.m2 = i218;
        int i219 = i218 ^ i212;
        m340Var.o2 = i219;
        int i220 = i219 ^ i194;
        int i221 = i215 ^ i196;
        m340Var.F0 = i221;
        int i222 = ((i221 ^ i213) & i204) ^ i216;
        m340Var.G1 = i222;
        int i223 = i222 ^ i38;
        m340Var.K = i223;
        int i224 = m340Var.C1;
        int i225 = i224 & (i78 ^ (i223 | i79));
        int i226 = (i82 ^ i73) ^ (i223 | i94);
        m340Var.R0 = i226;
        int i227 = i224 & (~(i95 ^ (i223 | i83)));
        int i228 = i223 | i93;
        int i229 = i224 & (~(i78 ^ (i223 | i87)));
        int i230 = ~i223;
        int i231 = i88 ^ (i202 & i230);
        int i232 = i67 | (i74 ^ (m340Var.x1 & i230));
        int i233 = i223 | i74;
        int i234 = i224 & ((i90 ^ i92) ^ (i223 | i201));
        int i235 = m340Var.j1 & i230;
        int i236 = i74 ^ i235;
        int i237 = i83 ^ (i223 | (i82 ^ i84));
        int i238 = i80 ^ (i223 | m340Var.p1);
        m340Var.p1 = i238;
        int i239 = i27 & (~(i238 ^ i89));
        int i240 = m340Var.K1;
        int i241 = (i188 ^ i183) & i182;
        int i242 = i87 ^ i73;
        int i243 = i72 ^ i86;
        int i244 = m340Var.Z1 ^ (i223 | i240);
        int i245 = i27 & (~(i244 ^ i75));
        int i246 = i244 ^ i81;
        int i247 = i224 & (~(i242 ^ i223));
        int i248 = i13 ^ i233;
        m340Var.T0 = i248;
        int i249 = i27 & (i13 ^ (i248 & i69));
        int i250 = m340Var.u1;
        int i251 = (i248 ^ i232) ^ i245;
        int i252 = i224 & (~(i86 & i223));
        int i253 = (i236 ^ (i67 | (i240 ^ i235))) ^ i239;
        int i254 = i74 ^ i233;
        int i255 = i238 ^ (i254 | i67);
        m340Var.s = i255;
        int i256 = i255 ^ i249;
        int i257 = i256 ^ (i251 & i250);
        m340Var.x1 = i257;
        int i258 = i257 ^ m340Var.b0;
        m340Var.b0 = i258;
        int i259 = (i256 ^ (i250 | i251)) ^ i11;
        m340Var.l0 = i259;
        int i260 = i246 ^ (i27 & (~(i254 ^ (i67 & (i80 ^ i233)))));
        m340Var.x0 = (i260 ^ (i250 | i253)) ^ m340Var.x0;
        int i261 = (i260 ^ (i253 & i250)) ^ i180;
        m340Var.l = i261;
        int i262 = (i202 ^ (i223 & i91)) ^ i225;
        int i263 = i224 & (~((i87 ^ i85) ^ (i243 & i230)));
        int i264 = (i68 ^ (i223 | i202)) ^ i234;
        int i265 = i237 ^ (i224 & (~((i67 ^ i84) & i230)));
        int i266 = ((((i215 ^ i190) ^ i241) ^ i209) ^ i217) ^ m340Var.b1;
        m340Var.b1 = i266;
        int i267 = m340Var.t0 ^ i266;
        int i268 = m340Var.c;
        int i269 = ~i268;
        int i270 = m340Var.k;
        int i271 = ~i266;
        int i272 = i270 & i271;
        int i273 = i12 & (i266 ^ i272);
        int i274 = i16 ^ i266;
        int i275 = i270 & (~i274);
        int i276 = i270 & i266;
        int i277 = i12 & i271;
        int i278 = i16 | i266;
        int i279 = i12 & (i278 ^ (i267 & i269));
        int i280 = i278 ^ i270;
        int i281 = i270 & i278;
        int i282 = i268 & (~(i275 ^ i278));
        int i283 = i268 | (i266 ^ i281);
        int i284 = i270 & (~i278);
        int i285 = i278 & i271;
        int i286 = i285 ^ i272;
        int i287 = i268 | i286;
        int i288 = i12 & (i286 ^ m340Var.R);
        int i289 = i266 & i16;
        int i290 = i289 ^ m340Var.c2;
        int i291 = i289 ^ i281;
        m340Var.j1 = i291;
        int i292 = i268 | i291;
        int i293 = i289 ^ m340Var.s0;
        int i294 = i29 & (~((i285 ^ (i290 & i269)) ^ (i12 & (~(i268 | i293)))));
        int i295 = i293 & i269;
        int i296 = i29 & (~(i282 ^ (i12 & (i291 ^ i295))));
        int i297 = i270 & i289;
        int i298 = i289 ^ i276;
        m340Var.Q1 = i298;
        int i299 = i298 ^ i287;
        m340Var.J0 = i299;
        int i300 = ((i299 ^ i277) ^ i296) ^ i63;
        m340Var.N = i300;
        int i301 = i284 & i269;
        int i302 = i289 ^ i270;
        int i303 = i12 & (~(i302 ^ i295));
        int i304 = i289 ^ i297;
        int i305 = i29 & (~((i289 ^ i295) ^ (i12 & (i304 ^ (i302 & i269)))));
        int i306 = (((i280 ^ i283) ^ i303) ^ i305) ^ i9;
        m340Var.E1 = i306;
        m340Var.T = (((i302 ^ (i278 & i269)) ^ i279) ^ i294) ^ m340Var.T;
        int i307 = i270 & i266 & i106;
        int i308 = i29 & (((i16 ^ i307) ^ i301) ^ i288);
        int i309 = m340Var.H ^ ((((i274 ^ i307) ^ i292) ^ i273) ^ i308);
        m340Var.H = i309;
        int i310 = m340Var.o ^ ((((i215 ^ i180) ^ i6) ^ i200) ^ i205);
        m340Var.o = i310;
        int i311 = m340Var.d1;
        int i312 = ~i310;
        int i313 = i68 ^ (i311 & i312);
        int i314 = m340Var.B0;
        int i315 = i186 ^ (i174 & (~(m340Var.A1 ^ (i170 | i314))));
        int i316 = m340Var.z1;
        int i317 = ~i316;
        int i318 = i170 & (~i314);
        int i319 = i214 ^ (i174 & (~(m340Var.e2 & i172)));
        int i320 = m340Var.a2;
        int i321 = i174 & (~(i176 ^ (i170 & (~i320))));
        int i322 = i108 ^ (i121 & i106);
        int i323 = i126 ^ i124;
        int i324 = i126 ^ (i115 & i106);
        int i325 = i2 & i5;
        int i326 = i316 | ((m340Var.j2 & i172) ^ i175);
        int i327 = i170 | m340Var.g1;
        int i328 = m340Var.N0;
        int i329 = m340Var.Q ^ (((i328 ^ i327) ^ m340Var.I1) ^ (i315 & i317));
        m340Var.Q = i329;
        int i330 = ~i329;
        int i331 = (((i114 ^ i111) ^ (i329 | i127)) ^ (i250 | ((i128 ^ (i104 & i106)) ^ ((i114 ^ i23) & i330)))) ^ i46;
        m340Var.h = i331;
        int i332 = i331 | i300;
        m340Var.w1 = i332;
        int i333 = ~i300;
        m340Var.W = i332 & i333;
        m340Var.v0 = i331 & i333;
        int i334 = i331 & i300;
        m340Var.L1 = i334;
        m340Var.H1 = i300 & (~i334);
        m340Var.n0 = i300 & (~i331);
        int i335 = i331 ^ i300;
        m340Var.I1 = i335;
        int i336 = m340Var.v ^ (((i122 ^ i105) ^ (i324 & i330)) ^ ((i119 ^ (i329 | i119)) | i250));
        m340Var.v = i336;
        int i337 = ((i103 ^ (i122 & i106)) ^ (i113 & i330)) | i250;
        int i338 = ((i323 ^ (i329 | i120)) ^ ((i322 ^ (i329 | (i108 ^ i21))) & (~i250))) ^ i204;
        m340Var.f2 = i338;
        int i339 = i338 & i261;
        int i340 = (~(i261 ^ i338)) & i306;
        int i341 = m340Var.V ^ (((i117 ^ i125) ^ ((i103 ^ (i109 & i106)) & i330)) ^ i337);
        m340Var.V = i341;
        int i342 = i341 & i333;
        m340Var.m1 = i342;
        m340Var.r0 = i300 ^ i342;
        m340Var.a1 = i341 & i300;
        int i343 = m340Var.M ^ (((i320 ^ (i170 | m340Var.d2)) ^ i179) ^ i326);
        m340Var.M = i343;
        int i344 = ~i343;
        int i345 = i2 & i344;
        int i346 = i99 | i345;
        int i347 = i2 & i343;
        int i348 = i99 & (i343 ^ i325);
        int i349 = (i343 ^ i224) ^ i310;
        int i350 = i68 ^ i343;
        int i351 = i224 & (~i350);
        int i352 = i350 ^ i224;
        int i353 = i224 & i344;
        int i354 = i310 & i343;
        int i355 = i3 | i343;
        int i356 = (~i355) & i2;
        int i357 = i68 & i344;
        int i358 = i224 & i357;
        int i359 = i310 | i358;
        int i360 = i224 & (~i357);
        int i361 = i2 | (i310 & (i357 ^ i358));
        int i362 = i343 | i357;
        int i363 = i310 & (i362 ^ i224);
        int i364 = i2 & i3 & i343;
        int i365 = i3 ^ i343;
        int i366 = i343 ^ (i2 & i365);
        int i367 = (~i366) & i99;
        int i368 = i366 | i99;
        int i369 = (~i365) & i2;
        int i370 = ~i99;
        int i371 = i369 & i370;
        m340Var.f1 = (i343 ^ i364) ^ i371;
        int i372 = i165 ^ i133;
        int i373 = i355 ^ i347;
        int i374 = i362 ^ i351;
        int i375 = i343 ^ i353;
        int i376 = i3 & i344;
        int i377 = i343 | i376;
        int i378 = i2 & i377;
        int i379 = i377 ^ i325;
        int i380 = (~i376) & i2;
        int i381 = i376 ^ i4;
        m340Var.a0 = (i365 ^ i380) ^ (i381 & i370);
        int i382 = i381 ^ i99;
        int i383 = (i376 ^ i356) & i370;
        int i384 = i99 | (i355 ^ i380);
        int i385 = i343 & i5;
        int i386 = i343 & (~i385);
        int i387 = i386 ^ i4;
        int i388 = i387 ^ i101;
        int i389 = i387 ^ i346;
        int i390 = i386 ^ i368;
        int i391 = i386 ^ i347;
        m340Var.Z1 = i367 ^ i391;
        m340Var.J = i99 | i391;
        int i392 = (i385 ^ i378) ^ i371;
        int i393 = i356 ^ ((i2 & i385) & i370);
        int i394 = i385 ^ i380;
        m340Var.B1 = i394 ^ i348;
        m340Var.r = i379 ^ (i99 & (~(i343 ^ i345)));
        int i395 = i68 & i343;
        int i396 = i224 & i395;
        int i397 = (m340Var.V0 ^ i395) & i312;
        int i398 = ~i2;
        int i399 = i343 | i68;
        int i400 = (i399 ^ i353) | i310;
        int i401 = i399 | i2;
        int i402 = m340Var.w;
        int i403 = ~i402;
        int i404 = i343 & (~i68);
        int i405 = i224 & (~i404);
        int i406 = i399 ^ i405;
        int i407 = (i406 ^ ((i395 ^ i360) & i398)) | i402;
        int i408 = i310 & (~i405);
        int i409 = m340Var.D ^ (((i352 ^ (i405 & i312)) ^ ((i375 ^ i408) & i398)) ^ ((i396 ^ i401) & i403));
        m340Var.D = i409;
        int i410 = i224 & i404;
        int i411 = i402 | (i313 ^ (i2 | i410));
        int i412 = i410 ^ i68;
        int i413 = ((i349 ^ (i2 | ((i310 & (~i412)) ^ i68))) ^ i411) ^ i6;
        m340Var.i1 = i413;
        int i414 = i402 | ((i375 ^ i400) ^ ((i412 ^ i354) & i398));
        int i415 = i185 ^ i187;
        int i416 = i156 ^ (i143 & i146);
        int i417 = i134 ^ i145;
        int i418 = (((i406 ^ i363) ^ i361) ^ i414) ^ m340Var.d0;
        m340Var.d0 = i418;
        int i419 = i372 ^ i155;
        int i420 = (i160 ^ i161) ^ i154;
        m340Var.g1 = i259 | (i341 & (~i418));
        int i421 = ((((i68 ^ i353) ^ i359) ^ ((i374 ^ i397) & i398)) ^ i407) ^ m340Var.Z;
        m340Var.Z = i421;
        int i422 = (i319 ^ (i316 | ((i170 & (~i328)) ^ i321))) ^ m340Var.y;
        m340Var.y = i422;
        int i423 = ~i156;
        int i424 = ((i162 ^ (i422 & (i134 ^ i137))) ^ (i268 | ((i159 ^ i166) ^ ((~(i163 ^ i136)) & i422)))) ^ i25;
        m340Var.L0 = i424;
        int i425 = (((((~i420) & i422) ^ i420) & i269) ^ (i419 ^ (i422 & i423))) ^ i50;
        m340Var.p = i425;
        m340Var.h1 = i425 & i333;
        m340Var.Z0 = i335 ^ i425;
        int i426 = i422 & i158;
        m340Var.t = ((i417 ^ ((~(i372 ^ i144)) & i422)) ^ (i268 | (i416 ^ (i422 & ((i165 ^ i161) ^ i164))))) ^ i178;
        int i427 = (((i372 ^ (i150 & i146)) ^ ((~(i149 ^ i148)) & i422)) ^ (((i151 ^ i136) ^ (i422 & i157)) & i269)) ^ m340Var.L;
        m340Var.L = i427;
        m340Var.n = i409 ^ i427;
        int i428 = i336 | i427;
        m340Var.V1 = i428;
        m340Var.U1 = (~i336) & i427;
        int i429 = i409 & i427;
        m340Var.c1 = i429;
        m340Var.P0 = i258 & i429;
        m340Var.M0 = i428;
        int i430 = (~i409) & i427;
        m340Var.A0 = i430;
        m340Var.N1 = (~i430) & i427;
        m340Var.C0 = i258 & i427;
        m340Var.v1 = i428;
        m340Var.B = i409 | i427;
        int i431 = i409 & (~i427);
        m340Var.m0 = i431;
        m340Var.b = i431 | i427;
        int i432 = (i415 ^ (i316 | (i318 ^ ((i170 & (~m340Var.H0)) & i174)))) ^ i35;
        m340Var.S = i432;
        int i433 = ((i226 ^ i252) ^ ((~i263) & i432)) ^ i170;
        m340Var.n1 = i433;
        int i434 = i433 | i261;
        int i435 = i338 & (~i434);
        int i436 = ~i306;
        int i437 = (i434 ^ i338) & i306;
        int i438 = i338 ^ ((~(i338 & i434)) & i306);
        int i439 = ~i261;
        int i440 = i434 & i439;
        int i441 = i338 & (~i440);
        int i442 = (i433 ^ i441) & i306;
        int i443 = (~(i440 ^ i435)) & i306;
        int i444 = i338 & i433;
        int i445 = ~i433;
        int i446 = i261 & i445;
        int i447 = i338 & i445;
        int i448 = (~(i261 ^ i447)) & i306;
        int i449 = i433 & i261;
        int i450 = (~(i338 & i449)) & i306;
        int i451 = (~i449) & i261;
        m340Var.y0 = (i413 & (~((i434 ^ i444) ^ ((~i451) & i306)))) ^ (i338 ^ ((i451 ^ i435) | i306));
        int i452 = i449 ^ i338;
        int i453 = i413 & ((i452 & i306) ^ i261);
        int i454 = (i449 ^ i441) ^ i340;
        m340Var.B0 = i438 ^ (i413 & (~(i447 ^ i437)));
        int i455 = i444 & i306;
        m340Var.d2 = i453 ^ i455;
        int i456 = i413 & (~i455);
        int i457 = i433 & i439;
        m340Var.X = i454 ^ (i413 & (i457 ^ i448));
        int i458 = i449 ^ (i338 & i457);
        m340Var.h2 = (i452 ^ (i434 & i436)) ^ (i413 & (~(i306 | i458)));
        int i459 = i413 & (~(i458 ^ (i433 & i306)));
        int i460 = i433 ^ i261;
        m340Var.h0 = i456 ^ ((i460 ^ i339) ^ i450);
        m340Var.N0 = ((i449 ^ (i338 & i460)) ^ i442) ^ i413;
        m340Var.M1 = ((i446 ^ (i338 & (~i460))) ^ i443) ^ i459;
        int i461 = (i262 ^ (((i201 ^ i228) ^ i229) & i432)) ^ m340Var.f;
        m340Var.f = i461;
        int i462 = i170 ^ i190;
        int i463 = i181 & i182;
        int i464 = i242 ^ i247;
        int i465 = ~i309;
        m340Var.k1 = i309 | i461;
        int i466 = i461 ^ i421;
        int i467 = i309 | i466;
        m340Var.Q0 = i466 ^ i467;
        m340Var.d1 = i466 ^ i309;
        int i468 = i461 & i465;
        m340Var.W0 = i466 ^ i468;
        int i469 = (~i461) & i421;
        m340Var.X1 = i469 ^ (i469 & i465);
        int i470 = ~i421;
        int i471 = i461 & i470;
        m340Var.E0 = i471 & i465;
        int i472 = i461 & i421;
        m340Var.e2 = i472;
        int i473 = (~i472) & i421;
        int i474 = i309 | i473;
        m340Var.P1 = i472 ^ i474;
        m340Var.a2 = i473 ^ i474;
        m340Var.g0 = i461 ^ i474;
        m340Var.X0 = i472 ^ i309;
        m340Var.l2 = i472 & i465;
        int i475 = i421 | i461;
        int i476 = i475 & i465;
        m340Var.C = i473 ^ i476;
        m340Var.A1 = (i309 | i475) ^ i475;
        m340Var.u0 = i472 ^ i476;
        m340Var.n2 = i475 ^ (i309 | i421);
        int i477 = (i475 & i470) | i309;
        m340Var.t1 = i421 ^ i477;
        m340Var.c2 = i471 ^ i477;
        m340Var.V0 = i475 ^ i467;
        m340Var.z0 = i475 ^ i468;
        m340Var.g2 = i469 ^ i468;
        m340Var.x = (i265 ^ (i432 & i464)) ^ i39;
        int i478 = ((i432 & (~i264)) ^ (i231 ^ i227)) ^ i7;
        m340Var.l1 = i478;
        int i479 = i478 & i436;
        m340Var.D0 = i479;
        m340Var.K0 = (~i479) & i478;
        m340Var.b2 = i478 & i306;
        int i480 = (~i478) & i306;
        m340Var.S1 = i480;
        m340Var.H0 = i480 | i478;
        m340Var.s0 = i306 | i478;
        m340Var.J1 = i478 & i424;
        int i481 = (i220 ^ (i204 & ((i193 & (~(i189 ^ (i170 & i182)))) ^ (i462 ^ i463)))) ^ m340Var.a;
        m340Var.a = i481;
        m340Var.t0 = i382 ^ (i481 | (i373 ^ i383));
        m340Var.o0 = i389 ^ (i481 | i393);
        int i482 = ~i481;
        int i483 = m340Var.k0;
        m340Var.r1 = (((i388 ^ (i392 & i482)) & i483) ^ ((i394 ^ i383) ^ ((i379 ^ i384) | i481))) ^ m340Var.r1;
        int i484 = i481 & i138;
        int i485 = (i130 & (i129 | i484)) ^ i481;
        m340Var.R = i485;
        m340Var.Y0 = (i485 ^ i141) & i422;
        int i486 = i130 & i484;
        m340Var.j2 = i486;
        int i487 = (~i484) & i140;
        m340Var.R1 = i484 ^ i486;
        m340Var.o1 = (~(i102 ^ (i390 & i482))) & i483;
        int i488 = i481 | i129;
        int i489 = i130 & (~i488);
        m340Var.y1 = i489;
        m340Var.O0 = i483 & (~(i426 ^ (i489 ^ i167)));
        m340Var.O1 = (~(i488 ^ i131)) & i140;
        m340Var.i2 = (~(i488 ^ i130)) & i140;
        int i490 = i129 & i482;
        int i491 = i129 & (~i490);
        m340Var.p0 = i491;
        m340Var.I0 = i491 ^ i131;
        m340Var.S0 = i130 & i490;
        int i492 = i490 ^ i130;
        int i493 = (~i140) & i492;
        m340Var.q0 = (~i493) & i422;
        m340Var.W1 = i492 ^ i487;
        m340Var.k2 = (i489 ^ i493) & i422;
        m340Var.f0 = (i130 & i481) ^ i481;
        int i494 = i481 ^ i129;
        m340Var.U0 = i494;
        m340Var.D1 = ((i494 ^ i130) & i140) ^ i485;
    }

    @Override // defpackage.kx30
    public void g(int i, int i2, v42 v42Var, byte[] bArr) {
        yx40 yx40VarA;
        rd50 rd50Var = (rd50) this.c;
        rd50Var.h(i2 + i, bArr);
        rd50Var.j(i);
        ArrayList arrayList = new ArrayList();
        while (rd50Var.n() > 0) {
            i150.e("Incomplete Mp4Webvtt Top Level box header found.", rd50Var.n() >= 8);
            int iO = rd50Var.o() - 8;
            if (rd50Var.o() == 1987343459) {
                CharSequence charSequenceA = null;
                vw40 vw40VarB = null;
                while (iO > 0) {
                    i150.e("Incomplete vtt cue box header found.", iO >= 8);
                    int iO2 = rd50Var.o();
                    int iO3 = rd50Var.o();
                    int i3 = iO - 8;
                    int i4 = iO2 - 8;
                    byte[] bArr2 = rd50Var.a;
                    int i5 = rd50Var.b;
                    int i6 = vi50.a;
                    String str = new String(bArr2, i5, i4, StandardCharsets.UTF_8);
                    rd50Var.k(i4);
                    if (iO3 == 1937011815) {
                        z130 z130Var = new z130();
                        oy30.f(str, z130Var);
                        vw40VarB = z130Var.b();
                    } else if (iO3 == 1885436268) {
                        charSequenceA = oy30.a(null, str.trim(), Collections.EMPTY_LIST);
                    }
                    iO = i3 - i4;
                }
                if (charSequenceA == null) {
                    charSequenceA = "";
                }
                if (vw40VarB != null) {
                    vw40VarB.a = charSequenceA;
                    yx40VarA = vw40VarB.a();
                } else {
                    Pattern pattern = oy30.a;
                    z130 z130Var2 = new z130();
                    z130Var2.c = charSequenceA;
                    yx40VarA = z130Var2.b().a();
                }
                arrayList.add(yx40VarA);
            } else {
                rd50Var.k(iO);
            }
        }
        v42Var.mo566a(new cx30(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // defpackage.i33
    public void g0(int i) {
        synchronized (((sb60) this.c).e) {
            sb60 sb60Var = (sb60) this.c;
            sb60Var.h = null;
            sb60Var.e.notifyAll();
        }
    }

    @Override // defpackage.bs60
    public void h(JsonWriter jsonWriter) throws IOException {
        Object obj = mt60.b;
        jsonWriter.name("params").beginObject();
        byte[] bArr = (byte[]) this.c;
        int length = bArr.length;
        String strEncodeToString = Base64.encodeToString(bArr, 0);
        if (length < 10000) {
            jsonWriter.name("body").value(strEncodeToString);
        } else {
            String strA = sp50.a(strEncodeToString, "MD5");
            if (strA != null) {
                jsonWriter.name("bodydigest").value(strA);
            }
        }
        jsonWriter.name("bodylength").value(length);
        jsonWriter.endObject();
    }

    @Override // defpackage.i33
    public void h0(Bundle bundle) {
        synchronized (((sb60) this.c).e) {
            try {
                sb60 sb60Var = (sb60) this.c;
                z640 z640Var = (z640) sb60Var.f;
                if (z640Var != null) {
                    sb60Var.h = (b740) z640Var.getService();
                }
            } catch (DeadObjectException e) {
                zvz.U("Unable to obtain a cache service instance.", e);
                sb60.H((sb60) this.c);
            }
            ((sb60) this.c).e.notifyAll();
        }
    }

    @Override // defpackage.ko50
    public cv40 i(jo50 jo50Var) {
        return ((tn50) this.c).b(jo50Var);
    }

    public boolean k() {
        ln60 ln60Var = (ln60) this.c;
        if (!TextUtils.isEmpty(ln60Var.c)) {
            return false;
        }
        qc60 qc60Var = ln60Var.j;
        ln60.e(qc60Var);
        return qc60Var.c2(3);
    }

    @Override // defpackage.hg60
    public Object l(String str) {
        jg60 jg60Var = (jg60) this.c;
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            Provider provider = Security.getProvider(strArr[i]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                return jg60Var.c(str, (Provider) it.next());
            } catch (Exception unused) {
            }
        }
        return jg60Var.c(str, null);
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 2:
                to30 to30Var = (to30) ((hp30) mh1Var).getService();
                TelemetryData telemetryData = (TelemetryData) obj;
                to30Var.getClass();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(to30Var.d);
                int i = rn30.a;
                if (telemetryData == null) {
                    parcelObtain.writeInt(0);
                } else {
                    parcelObtain.writeInt(1);
                    telemetryData.writeToParcel(parcelObtain, 0);
                }
                try {
                    to30Var.c.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    heyVar.b(null);
                    return;
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            default:
                e470 e470Var = new e470(heyVar, (byte) 2);
                k560 k560Var = (k560) ((lp50) mh1Var).getService();
                k560Var.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
                int i2 = oq40.a;
                parcelObtain2.writeStrongBinder(e470Var);
                parcelObtain2.writeInt(1);
                ((DeleteBytesRequest) obj).writeToParcel(parcelObtain2, 0);
                k560Var.g0(13, parcelObtain2);
                return;
        }
    }

    @Override // defpackage.zt40
    public void o(int i, boolean z, String str, String str2) {
        ((e840) this.c).c();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        sq40 sq40Var = (sq40) this.c;
        if (task.isCanceled()) {
            sq40Var.cancel(false);
            return;
        }
        if (task.isSuccessful()) {
            Object result = task.getResult();
            if (result == null) {
                result = xr60.e;
            }
            if (xr60.h.k(sq40Var, null, result)) {
                sq40.d(sq40Var);
                return;
            }
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            ea20.q();
            return;
        }
        if (xr60.h.k(sq40Var, null, new fp60(exception))) {
            sq40.d(sq40Var);
        }
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 5:
                g470.A.g.h("SignalGeneratorImpl.initializeWebViewForSignalCollection", th);
                r340 r340Var = (r340) obj;
                sa50 sa50Var = r340Var.m;
                Pair pair = new Pair("sgf_reason", th.getMessage());
                Pair pair2 = new Pair("se", "query_g");
                Pair pair3 = new Pair("ad_format", jo.BANNER.name());
                Pair pair4 = new Pair("rtype", Integer.toString(6));
                Pair pair5 = new Pair("scar", "true");
                AtomicInteger atomicInteger = r340Var.E;
                p2j.R(sa50Var, "sgf", pair, pair2, pair3, pair4, pair5, new Pair("sgi_rn", Integer.toString(atomicInteger.get())));
                zvz.U("Failed to initialize webview for loading SDKCore. ", th);
                qa40 qa40Var = xa40.q9;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && !r340Var.D.get()) {
                    if (atomicInteger.getAndIncrement() < ((Integer) qb40Var.c.a(xa40.r9)).intValue()) {
                        r340Var.d4();
                    }
                    break;
                }
                break;
            case 11:
                ((nz40) obj).f.C0(false);
                break;
            case 13:
                if (((Boolean) qb40.d.c.a(xa40.c5)).booleanValue()) {
                    g470.A.g.g("omid native display exp", th);
                }
                break;
        }
    }

    @Override // defpackage.zsk
    public void t(uc50 uc50Var) {
        try {
            ((qj40) this.c).l(uc50Var.o());
        } catch (RemoteException e) {
            zvz.U("", e);
        }
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        gs40 gs40Var = (gs40) this.c;
        ((ku60) obj).k(gs40Var);
        int i = gs40Var.a;
    }

    private final void m(Throwable th) {
    }

    private final void p(Throwable th) {
    }

    public /* synthetic */ yg20(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj2;
    }

    public /* synthetic */ yg20(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
