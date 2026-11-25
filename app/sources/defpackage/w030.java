package defpackage;

import android.app.PendingIntent;
import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzden;
import com.google.android.gms.internal.ads.zzfaw;
import com.google.android.gms.internal.location.zzed;
import com.google.android.gms.internal.location.zzeh;
import com.google.android.gms.internal.measurement.zzjc$zzb;
import com.google.android.gms.internal.wearable.zzbn;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.wearable.internal.zzf;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class w030 implements xz30, i340, zv50, au40, iys, a350, zt40, spi, c660, or50, bz40, lo50, c060, g750, lg60 {
    public final /* synthetic */ byte b;
    public Object c;

    public w030(av40 av40Var, Context context, String str, zzr zzrVar) {
        this.b = (byte) 9;
        tl60 tl60VarA = tl60.a(context);
        tl60 tl60VarA2 = tl60.a(zzrVar);
        tl60 tl60VarA3 = tl60.a(str);
        rl60 rl60VarB = rl60.b(new ya50(av40Var.x, (byte) 15));
        rl60 rl60VarB2 = rl60.b(new bn50(av40Var.E0, (byte) 2));
        this.c = rl60.b(new ae40(tl60VarA, tl60VarA2, tl60VarA3, rl60.b(new ar40(tl60VarA, (wl60) av40Var.c, (sl60) av40Var.A, rl60VarB, rl60VarB2, (byte) 18)), rl60VarB, rl60VarB2, av40Var.j, av40Var.C, av40Var.x));
    }

    public void A(int i, Object obj, le50 le50Var) throws zzbn {
        qh40 qh40Var = (qh40) this.c;
        v140 v140Var = (v140) obj;
        qh40Var.j((i << 3) | 2);
        qh40Var.j(v140Var.a(le50Var));
        le50Var.f(v140Var, qh40Var.a);
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 10:
                ((b150) obj).y0((zzden) this.c);
                break;
            case 11:
                ((k250) obj).q0((zzbud) this.c);
                break;
            case 24:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                int i2 = ((at60) this.c).n;
                ow60Var.i(ow60Var.g(), 6, new s760((byte) 9));
                break;
            default:
                ((ku60) obj).c((IOException) this.c);
                break;
        }
    }

    @Override // defpackage.au40
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void mo667b() {
        g470.A.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        n35 n35Var = (n35) this.c;
        long j = n35Var.c;
        ArrayList arrayList = (ArrayList) n35Var.e;
        arrayList.add(Long.valueOf(jCurrentTimeMillis - j));
        zvz.N("LoadNewJavascriptEngine(onEngLoaded) latency is " + String.valueOf(arrayList.get(0)) + " ms.");
        m170.l.postDelayed(new kh40((wh40) n35Var.d, (vh40) n35Var.b, (hh40) n35Var.f, arrayList, j, (byte) 0), (long) ((Integer) qb40.d.c.a(xa40.b)).intValue());
    }

    @Override // defpackage.c660
    public /* bridge */ /* synthetic */ void c(Object obj) {
        ((od50) this.c).c.T0((zp50) obj);
    }

    @Override // defpackage.xz30
    public void d(MessageDigest[] messageDigestArr, long j, int i) {
        ByteBuffer byteBufferSlice;
        synchronized (((ByteBuffer) this.c)) {
            int i2 = (int) j;
            ((ByteBuffer) this.c).position(i2);
            ((ByteBuffer) this.c).limit(i2 + i);
            byteBufferSlice = ((ByteBuffer) this.c).slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // defpackage.zv50
    public void e(int i, long j) {
        ((rc2) this.c).v(i, System.currentTimeMillis() - j);
    }

    @Override // defpackage.i340
    public void f(byte[] bArr, byte[] bArr2) {
        m340 m340Var = (m340) this.c;
        int i = m340Var.X;
        int i2 = m340Var.H;
        int i3 = i & i2;
        int i4 = ~i;
        int i5 = i2 & i4;
        int i6 = (~i5) & i2;
        int i7 = i | i2;
        int i8 = m340Var.X0;
        int i9 = m340Var.o;
        int i10 = i8 ^ i9;
        int i11 = (m340Var.P0 ^ i10) ^ m340Var.x0;
        int i12 = m340Var.g;
        int i13 = ~i12;
        int i14 = ((i11 & i13) ^ m340Var.n0) ^ m340Var.Z;
        m340Var.Z = i14;
        int i15 = (((i10 ^ m340Var.J0) ^ m340Var.F1) ^ m340Var.w0) ^ m340Var.D;
        m340Var.D = i15;
        int i16 = m340Var.b0;
        int i17 = ~i16;
        int i18 = m340Var.n;
        int i19 = m340Var.O0 ^ ((~m340Var.A0) & i18);
        int i20 = ~i18;
        int i21 = m340Var.I1;
        int i22 = i21 & i20;
        int i23 = m340Var.D0;
        int i24 = i23 ^ i22;
        int i25 = m340Var.L;
        int i26 = i25 & i24;
        int i27 = m340Var.D1 ^ ((~m340Var.y1) & i18);
        int i28 = i25 & (m340Var.z0 ^ (i18 & i23));
        int i29 = m340Var.F0 ^ (m340Var.z1 & i18);
        int i30 = m340Var.h0;
        int i31 = i29 ^ i28;
        int i32 = i30 | i31;
        int i33 = i30 & i31;
        int i34 = m340Var.J1 ^ ((~m340Var.K1) & i18);
        int i35 = m340Var.G1;
        int i36 = i34 ^ i26;
        int i37 = i19 ^ (i25 & (~(m340Var.x1 ^ ((~i35) & i18))));
        int i38 = m340Var.a0 ^ (i36 ^ ((~i30) & i37));
        m340Var.a0 = i38;
        int i39 = (i38 ^ i12) ^ m340Var.K0;
        int i40 = i38 | i12;
        int i41 = m340Var.S;
        int i42 = i41 & (~i40);
        int i43 = m340Var.C;
        int i44 = (~i42) & i43;
        int i45 = m340Var.s0;
        int i46 = i45 ^ i44;
        int i47 = i38 ^ i41;
        int i48 = (~i38) & i12;
        int i49 = ~i43;
        int i50 = m340Var.i0;
        int i51 = i50 & i48 & i49;
        int i52 = m340Var.u0 ^ i48;
        int i53 = i41 & i48;
        int i54 = i46 ^ (i50 & (~(m340Var.p1 ^ (i41 & (~i48)))));
        int i55 = i38 & i12;
        int i56 = (i55 ^ i53) & i49;
        int i57 = i41 & i55;
        int i58 = i45 ^ (i43 | (i40 ^ i57));
        int i59 = i50 & (~(m340Var.E1 ^ ((i38 ^ i57) | i43)));
        int i60 = i38 ^ m340Var.e1;
        int i61 = i60 & i49;
        int i62 = i50 & i61;
        int i63 = i38 & i13;
        int i64 = i12 | i63;
        int i65 = i50 & ((i64 ^ i53) ^ i61);
        int i66 = i47 ^ (i64 & i49);
        int i67 = i50 & (~(i64 ^ m340Var.B0));
        int i68 = m340Var.K;
        int i69 = i68 & (~(i52 ^ i67));
        int i70 = (i54 ^ (i68 & ((i47 ^ (i43 & (i41 & i64))) ^ i51))) ^ m340Var.f;
        m340Var.f = i70;
        int i71 = ~i70;
        int i72 = i14 & i71;
        int i73 = i70 | i14;
        int i74 = i14 ^ i70;
        int i75 = ~(i14 & i70);
        int i76 = i15 & i71;
        int i77 = i70 | i15;
        m340Var.n0 = i76;
        int i78 = ((i66 ^ i59) ^ (i68 & (~(((i41 & (~i63)) ^ i56) ^ m340Var.Q0)))) ^ m340Var.r;
        m340Var.r = i78;
        int i79 = ((i58 ^ i65) ^ (i68 & (~((i60 ^ (i43 & (i63 ^ i53))) ^ i62)))) ^ m340Var.d;
        m340Var.d = i79;
        int i80 = m340Var.J;
        int i81 = ~i80;
        int i82 = i79 & i80;
        int i83 = m340Var.x ^ ((i39 ^ (i50 & (~(i43 & (i63 ^ (i41 & i63)))))) ^ i69);
        m340Var.x = i83;
        int i84 = i70 & i75;
        int i85 = (i36 ^ (i30 & (~i37))) ^ m340Var.k0;
        m340Var.k0 = i85;
        int i86 = m340Var.M;
        int i87 = i86 & i85;
        int i88 = m340Var.c0;
        int i89 = ~i85;
        int i90 = i88 & i89;
        int i91 = m340Var.E;
        int i92 = ~i91;
        int i93 = m340Var.H1 & i89;
        int i94 = m340Var.C0;
        int i95 = i94 ^ i93;
        int i96 = i94 ^ (m340Var.s1 & i85);
        int i97 = i88 ^ i85;
        int i98 = m340Var.b1 ^ i97;
        int i99 = i91 & (~i98);
        int i100 = i86 & i97;
        int i101 = m340Var.U0;
        int i102 = m340Var.a;
        int i103 = (~(i101 ^ ((i90 ^ i100) & i91))) & i102;
        int i104 = ((~i97) & i86) ^ i88;
        int i105 = i86 & i89;
        int i106 = m340Var.H0 ^ (i85 & (~m340Var.G0));
        int i107 = ~m340Var.R0;
        int i108 = m340Var.L0;
        int i109 = (i96 ^ (i102 & (i108 ^ (i85 & i107)))) ^ m340Var.F;
        m340Var.F = i109;
        int i110 = (i95 ^ ((i108 ^ (m340Var.g1 & i89)) & i102)) ^ m340Var.B;
        m340Var.B = i110;
        int i111 = i110 | i80;
        int i112 = i85 | i88;
        int i113 = i112 ^ m340Var.Z0;
        int i114 = i113 ^ m340Var.I0;
        int i115 = i102 & (i113 ^ ((i86 & i90) & i92));
        int i116 = i90 ^ (i86 & i112);
        int i117 = i116 & i91;
        int i118 = (~(i104 ^ (i91 & (~(i112 ^ i100))))) & i102;
        int i119 = m340Var.U;
        int i120 = ~i119;
        int i121 = i112 & i89;
        int i122 = (~i121) & i86;
        int i123 = i91 & (~i122);
        int i124 = i102 & (~(i116 ^ ((i90 ^ i122) & i92)));
        int i125 = i91 | (i121 ^ m340Var.t0);
        int i126 = i85 & (~i88) & i86;
        int i127 = (((i98 ^ i125) ^ (i102 & (i104 ^ (i91 & (~(i121 ^ i126)))))) ^ (((i104 ^ i99) ^ i118) & i120)) ^ i30;
        m340Var.h0 = i127;
        int i128 = i85 ^ i105;
        m340Var.A1 = (i106 ^ (i102 & (~(m340Var.f1 ^ (i85 & (~m340Var.A1)))))) ^ i18;
        int i129 = i102 & (~(m340Var.o0 ^ (m340Var.r0 & i85)));
        int i130 = ((m340Var.k1 ^ (i85 & (~m340Var.m1))) ^ i129) ^ m340Var.P;
        m340Var.P = i130;
        int i131 = m340Var.y0;
        int i132 = i ^ (i130 | i131);
        int i133 = m340Var.C1;
        int i134 = i133 ^ (i130 | i7);
        int i135 = ~i130;
        int i136 = i2 & i135;
        int i137 = i133 ^ (i130 | i5);
        int i138 = i6 ^ (i133 & i135);
        int i139 = i131 & i135;
        int i140 = i133 ^ i130;
        int i141 = i & i135;
        int i142 = i3 ^ i141;
        int i143 = i5 & i135;
        int i144 = i ^ i141;
        int i145 = i133 ^ i139;
        int i146 = i130 | i2;
        int i147 = i88 & i85;
        int i148 = i85 & (~i147);
        int i149 = i102 & (i87 ^ (i91 & (~(m340Var.w1 ^ i148))));
        int i150 = i102 & (~((i148 ^ i126) ^ i123));
        int i151 = i119 | (i114 ^ (i102 & (i100 ^ (i147 & i91))));
        int i152 = i147 ^ i86;
        int i153 = i119 | ((i152 ^ (i91 | (i147 ^ i87))) ^ i103);
        int i154 = (((i152 ^ i91) ^ i115) ^ i151) ^ m340Var.j0;
        m340Var.j0 = i154;
        int i155 = i112 ^ (i86 & i147);
        int i156 = (((i155 ^ (i147 & i92)) ^ i124) ^ i153) ^ m340Var.l;
        m340Var.l = i156;
        int i157 = (((i155 ^ i117) ^ i150) ^ (((i128 ^ (i91 & i89)) ^ i149) & i120)) ^ m340Var.j;
        m340Var.j = i157;
        int i158 = i78 | i157;
        int i159 = ~i78;
        int i160 = i27 ^ (i25 & (~(i35 ^ (i18 & i21))));
        int i161 = (i160 ^ i33) ^ m340Var.I;
        m340Var.I = i161;
        int i162 = m340Var.k;
        int i163 = i161 ^ i162;
        int i164 = m340Var.e0;
        int i165 = i164 & i163;
        int i166 = m340Var.c;
        int i167 = i163 | i166;
        int i168 = (~i163) & i164;
        int i169 = ~i166;
        int i170 = m340Var.A;
        int i171 = (i162 ^ i165) & i170;
        int i172 = i163 ^ i164;
        int i173 = ~i161;
        int i174 = i162 & i173;
        int i175 = i164 & i174;
        int i176 = i166 | (i162 ^ i175);
        int i177 = ~i162;
        int i178 = i164 & i161 & i177;
        int i179 = i170 & (~(i178 ^ (i166 & i178)));
        int i180 = (i178 ^ (i175 & i169)) & i170;
        int i181 = i173 & i164;
        int i182 = i161 | i162;
        int i183 = i164 & i182;
        int i184 = (~i182) & i164;
        int i185 = i166 | i184;
        int i186 = i174 ^ i165;
        int i187 = i182 & i177;
        int i188 = i170 & (~((i187 ^ i178) ^ (i186 & i169)));
        int i189 = (~(i187 ^ i181)) & i166;
        int i190 = (m340Var.M1 ^ (i161 & m340Var.O1)) ^ m340Var.v;
        m340Var.v = i190;
        int i191 = (~i15) & i190;
        int i192 = i191 & i71;
        m340Var.O1 = i191 ^ i70;
        int i193 = i15 & i190;
        m340Var.D1 = ((~i193) & i190) ^ i76;
        m340Var.B0 = i193 ^ i70;
        m340Var.K1 = (i193 & i71) ^ i193;
        int i194 = i70 | i190;
        m340Var.Q0 = i15 ^ i194;
        m340Var.M1 = (i15 & (~i190)) ^ i192;
        m340Var.o1 = (i190 & i71) ^ i190;
        int i195 = i15 ^ i190;
        int i196 = i190 | i15;
        m340Var.x0 = i196 ^ i77;
        m340Var.n1 = i190 ^ (i196 & i71);
        m340Var.l1 = i196 ^ (i195 & i71);
        m340Var.j1 = i194;
        m340Var.B1 = i195 ^ i194;
        int i197 = i161 ^ i181;
        int i198 = i166 & i197;
        int i199 = i170 & (~(i184 ^ (i197 | i166)));
        int i200 = m340Var.s;
        int i201 = (i163 ^ i168) & i169;
        int i202 = i197 ^ i198;
        int i203 = m340Var.z ^ (((i183 ^ i176) ^ i188) ^ (((i197 ^ i189) ^ i199) & i200));
        m340Var.z = i203;
        int i204 = i203 | i158;
        int i205 = (m340Var.v1 ^ (i161 & (~m340Var.p0))) ^ m340Var.h;
        m340Var.h = i205;
        int i206 = i15 & i205;
        m340Var.v1 = i206 ^ (i206 & i17);
        int i207 = i154 & i205;
        int i208 = i16 | i205;
        int i209 = ~i205;
        m340Var.d1 = (i15 & i209) ^ i208;
        int i210 = i205 & i17;
        int i211 = i200 & (~(i202 ^ (i170 & (i161 ^ ((~i181) & i166)))));
        int i212 = m340Var.N ^ (((i172 ^ i185) ^ i180) ^ (i200 & (i201 ^ (i170 & (~(i178 ^ (i181 & i169)))))));
        m340Var.N = i212;
        int i213 = m340Var.d0;
        int i214 = i213 ^ i212;
        m340Var.L1 = i214;
        int i215 = m340Var.l0;
        int i216 = ~i215;
        int i217 = i154 & i212;
        int i218 = i205 ^ i212;
        int i219 = i218 ^ i154;
        int i220 = i154 & (~i218);
        int i221 = i212 | i213;
        int i222 = i215 | i212;
        int i223 = i212 & i209;
        int i224 = i154 & i223;
        int i225 = ~i223;
        int i226 = i83 & (i205 ^ (i154 & i225));
        int i227 = i154 & i205 & i212;
        int i228 = ~i212;
        int i229 = i205 & i228;
        int i230 = ~i229;
        int i231 = i154 & i230;
        int i232 = i154 & (i212 | i229);
        int i233 = i83 & (i223 ^ i232);
        int i234 = i154 & i229;
        int i235 = i83 & (~i234);
        int i236 = i83 & (~(i229 ^ i234));
        int i237 = i83 & (i212 ^ i217);
        int i238 = i205 | i212;
        int i239 = i154 & (~i238);
        int i240 = (m340Var.S0 ^ (m340Var.v0 & i161)) ^ m340Var.f0;
        m340Var.f0 = i240;
        int i241 = i145 ^ (i240 | (i130 | i133));
        int i242 = i240 & i81;
        int i243 = ~i110;
        int i244 = i242 ^ (i242 & i243);
        int i245 = (~(i240 ^ (i110 | i242))) & i79;
        int i246 = (i132 ^ ((~i141) & i240)) & i79;
        int i247 = i145 ^ ((~(i ^ (i130 | i))) & i240);
        int i248 = (i137 ^ (i240 & i4)) ^ i79;
        int i249 = ~i240;
        int i250 = i143 ^ (i240 & i140);
        int i251 = ~i79;
        int i252 = i240 | i79;
        int i253 = ((i246 ^ i247) ^ (i203 | ((i139 ^ (i240 & i146)) ^ (i79 | ((i ^ i136) & i240))))) ^ i68;
        m340Var.K = i253;
        int i254 = i250 & i251;
        int i255 = (i140 ^ (i146 & i249)) ^ (i79 | (i5 ^ ((i3 ^ i136) & i240)));
        int i256 = i79 & i81;
        int i257 = i80 & i240;
        int i258 = i257 & i243;
        int i259 = i244 ^ (i258 & i251);
        int i260 = i240 ^ i80;
        int i261 = i79 & (i260 ^ i258);
        int i262 = (i260 ^ i110) ^ i245;
        int i263 = i144 & i240;
        int i264 = ~i203;
        int i265 = i80 & i249;
        int i266 = i80 & (~i265);
        int i267 = i266 ^ i111;
        int i268 = i266 ^ i258;
        int i269 = (~i268) & i79;
        int i270 = i110 | i266;
        int i271 = (~(i80 ^ i270)) & i79;
        int i272 = i257 ^ i270;
        int i273 = i80 ^ (i265 & i243);
        int i274 = i80 ^ (i79 | i273);
        int i275 = i79 & i273;
        int i276 = i265 ^ i110;
        int i277 = i260 ^ (i110 | i265);
        int i278 = i156 | (i79 & i277);
        int i279 = ((i247 ^ ((i137 ^ (i240 | i138)) & i251)) ^ (((i139 ^ i263) ^ ((i134 ^ i263) | i79)) & i264)) ^ i102;
        m340Var.a = i279;
        int i280 = i110 | i240;
        int i281 = i240 | i80;
        int i282 = i281 ^ (i244 | i79);
        int i283 = (~(i281 ^ (i260 & i243))) & i79;
        int i284 = (~i281) & i79;
        int i285 = (i248 ^ (i203 | ((i136 & i240) ^ i254))) ^ i9;
        m340Var.o = i285;
        m340Var.b1 = (i255 ^ ((i241 ^ ((i145 ^ (i142 & i249)) & i251)) & i264)) ^ i200;
        int i286 = i162 & i161;
        int i287 = ~i286;
        int i288 = i170 & (~(i166 & (~(i187 ^ ((~(i162 & i287)) & i164)))));
        int i289 = i200 & (~((i161 ^ (i166 | (i286 ^ i178))) ^ i171));
        int i290 = i164 & i287;
        int i291 = m340Var.T ^ (((i172 ^ (i166 & (~i290))) ^ i288) ^ i211);
        m340Var.T = i291;
        int i292 = i205 & (~i291);
        int i293 = i15 & i292;
        int i294 = ~i292;
        int i295 = i15 & i294;
        m340Var.w0 = i293 ^ (i15 & i17);
        int i296 = i205 & i294;
        int i297 = i15 & (~i296);
        m340Var.A0 = i296 ^ i210;
        m340Var.y0 = i296 ^ (i16 | i296);
        int i298 = i296 & i17;
        int i299 = i292 ^ i206;
        int i300 = i291 ^ i205;
        m340Var.K0 = (i300 ^ i297) ^ i298;
        int i301 = i15 & (~i300);
        m340Var.E0 = (i300 ^ (i15 & i291)) ^ i16;
        int i302 = i291 & i205;
        int i303 = i15 & i302;
        m340Var.P0 = i293 ^ ((i302 ^ i297) & i17);
        int i304 = i205 | i291;
        m340Var.G0 = i299 ^ (i16 & (~(i304 ^ i303)));
        int i305 = i15 & (~i304);
        int i306 = i291 & i209;
        int i307 = i15 & i306;
        m340Var.s = (i300 ^ i307) ^ (i295 & i17);
        int i308 = i16 & (~(i304 ^ i307));
        int i309 = i205 | i306;
        m340Var.t0 = (i309 ^ i301) ^ (i299 & i17);
        int i310 = i309 ^ i305;
        m340Var.x1 = (i304 ^ i293) ^ (i310 & i17);
        m340Var.k1 = i310 ^ i308;
        m340Var.r0 = i303 ^ ((i309 ^ i295) & i17);
        int i311 = i292 ^ (i15 & (~i306));
        m340Var.q0 = i311;
        m340Var.y1 = i311 ^ i208;
        int i312 = ((((i182 ^ i290) ^ i167) ^ i179) ^ i289) ^ m340Var.R;
        m340Var.R = i312;
        int i313 = i312 & i72;
        int i314 = i110 | i313;
        int i315 = i312 & (~i73) & i243;
        m340Var.G1 = i315;
        int i316 = i312 & i70;
        int i317 = (i14 ^ i316) & i243;
        int i318 = i312 & i75;
        int i319 = i70 ^ i318;
        int i320 = i312 & i74;
        int i321 = ((i84 ^ i313) ^ (i320 & i243)) | i80;
        int i322 = i110 & (~(i84 ^ i320));
        int i323 = i72 ^ i318;
        int i324 = i312 & (~i74);
        m340Var.S0 = i324;
        int i325 = i110 | i84;
        int i326 = (i14 ^ (i110 | (i70 ^ (i312 & (~(i73 & i71)))))) & i81;
        int i327 = i73 ^ i316;
        int i328 = i110 & (~i327);
        int i329 = i110 & i327;
        int i330 = i84 ^ i312;
        m340Var.J0 = i330;
        int i331 = i330 & i243;
        int i332 = i319 ^ (i110 | i330);
        m340Var.e1 = i332;
        int i333 = i312 & i73;
        int i334 = i333 & i243;
        int i335 = i127 | (i324 ^ i334);
        int i336 = i72 ^ i333;
        m340Var.p1 = i336;
        int i337 = i330 ^ (i243 & i336);
        m340Var.z0 = i337;
        int i338 = i337 ^ ((i14 ^ i334) & i81);
        m340Var.o0 = i338;
        int i339 = ((i321 ^ (i314 ^ i336)) ^ i335) ^ m340Var.u;
        m340Var.u = i339;
        int i340 = ~i339;
        int i341 = i253 & i340;
        int i342 = i253 & i339;
        int i343 = i80 | (i336 ^ i322);
        int i344 = i70 ^ (i312 & i14);
        m340Var.D0 = i344;
        int i345 = i74 ^ i312;
        m340Var.g1 = i345;
        m340Var.I0 = (((i315 ^ ((i328 ^ i345) & i81)) | i127) ^ i338) ^ i164;
        int i346 = (((i332 ^ ((i345 ^ i317) | i80)) & (~i127)) ^ ((i330 ^ i329) ^ i343)) ^ i12;
        m340Var.g = i346;
        m340Var.U = (((i323 ^ ((((i312 & i71) ^ i74) ^ i331) | i80)) | i127) ^ ((i344 ^ i325) ^ i326)) ^ i119;
        int i347 = ((i161 & (~m340Var.r1)) ^ m340Var.t1) ^ m340Var.V;
        m340Var.V = i347;
        int i348 = (i160 ^ i32) ^ m340Var.W;
        m340Var.W = i348;
        int i349 = m340Var.O;
        int i350 = i349 ^ i348;
        int i351 = m340Var.G;
        int i352 = i351 & i350;
        int i353 = m340Var.M0;
        int i354 = i353 ^ (i166 & i352);
        int i355 = i350 ^ i351;
        int i356 = m340Var.m0 ^ i355;
        int i357 = i166 & (~i355);
        int i358 = m340Var.T0;
        int i359 = i358 ^ i357;
        int i360 = m340Var.y;
        int i361 = ~i360;
        int i362 = ~i164;
        int i363 = (i265 ^ i280) ^ i284;
        int i364 = i272 ^ i283;
        int i365 = (i281 ^ i258) ^ i269;
        int i366 = i267 ^ i271;
        int i367 = m340Var.u1 ^ i348;
        m340Var.C0 = (i353 ^ (i166 & (~i367))) & i361;
        int i368 = i166 & i367;
        int i369 = ~i348;
        int i370 = i351 & i369;
        int i371 = i349 | i348;
        int i372 = i351 & (~i371);
        int i373 = i348 ^ i372;
        int i374 = i166 & (~(i371 ^ i370));
        int i375 = (i372 ^ i350) & i169;
        int i376 = i348 & (~i349);
        int i377 = ~i376;
        int i378 = i348 & i377;
        m340Var.J1 = i378;
        int i379 = i351 & i377;
        int i380 = (i373 ^ (i166 & (~(i349 ^ i379)))) & i361;
        int i381 = i360 | ((i376 ^ (i351 & i376)) ^ i368);
        int i382 = (i354 ^ (((i376 ^ m340Var.a1) ^ i374) & i361)) & i362;
        int i383 = i379 ^ i350;
        int i384 = i360 & (~(i358 ^ (i166 & (~i383))));
        int i385 = i166 & i383;
        int i386 = i369 & i349;
        m340Var.T0 = i386;
        int i387 = (i386 ^ (i166 & i386)) & i361;
        int i388 = i348 | i386;
        m340Var.a1 = i388;
        int i389 = i351 & i388;
        int i390 = m340Var.t ^ ((i356 ^ (i360 | ((i386 ^ i389) & i169))) ^ i382);
        m340Var.t = i390;
        int i391 = ~i390;
        int i392 = ((i262 ^ (i366 & i391)) ^ i278) ^ i41;
        m340Var.S = i392;
        m340Var.y = (((i277 ^ i275) ^ (i390 | i274)) ^ (i156 | (i364 ^ ((i268 ^ i256) & i391)))) ^ i360;
        int i393 = ~i156;
        m340Var.Q = (((i276 ^ i256) ^ (i390 | (i272 ^ i82))) ^ ((i282 ^ (i390 | i363)) & i393)) ^ m340Var.Q;
        int i394 = (((i259 ^ (i390 | (i244 ^ i252))) & i393) ^ (i365 ^ (((i260 ^ i270) ^ i261) & i391))) ^ i86;
        m340Var.M = i394;
        int i395 = i346 & i394;
        m340Var.h1 = i395;
        m340Var.O0 = i395;
        m340Var.d2 = i395 ^ i394;
        m340Var.f2 = i285 | i394;
        m340Var.F0 = (i394 ^ i346) ^ i285;
        int i396 = (i348 ^ (i359 & i361)) & i362;
        int i397 = i212 ^ i239;
        int i398 = (i212 & i225) ^ i234;
        int i399 = i229 ^ i231;
        int i400 = i349 ^ i389;
        m340Var.u1 = (i400 ^ i375) ^ i381;
        int i401 = i400 ^ i385;
        int i402 = i401 ^ i380;
        int i403 = ((i401 ^ i384) ^ i396) ^ m340Var.p;
        m340Var.p = i403;
        int i404 = i83 & (~(i223 ^ (i403 & (i223 ^ i217))));
        int i405 = i109 & ((i399 ^ ((i212 ^ i224) | i403)) ^ (i83 & (~(i399 ^ (i212 | i403)))));
        int i406 = i109 & ((i232 ^ (i403 & (~i398))) ^ i237);
        int i407 = i219 ^ (i403 & (~i207));
        int i408 = i83 & (i154 ^ (i403 & i207));
        int i409 = ((((i218 ^ i231) ^ (i403 & i398)) ^ i235) ^ i406) ^ i43;
        m340Var.C = i409;
        int i410 = i409 | i339;
        int i411 = (~i410) & i253;
        m340Var.Z0 = i339 ^ i411;
        int i412 = ~i409;
        int i413 = i253 & i412;
        m340Var.T1 = i413;
        m340Var.Y0 = i413;
        int i414 = ~i392;
        m340Var.i1 = i409 & i414;
        m340Var.W1 = i253 & i409;
        m340Var.g2 = (i409 & i339) ^ i341;
        int i415 = i409 ^ i413;
        m340Var.t1 = i415;
        m340Var.z1 = i415 & i414;
        int i416 = i339 & i412;
        int i417 = ~i416;
        m340Var.c2 = i410 ^ (i253 & i417);
        m340Var.Q1 = i416 ^ i253;
        int i418 = (~(i339 & i417)) & i253;
        int i419 = i409 ^ i339;
        m340Var.W0 = i419 ^ i342;
        m340Var.m1 = i419 ^ i418;
        m340Var.X0 = i339 ^ ((~i419) & i253);
        int i420 = i409 & i340;
        int i421 = i253 & i420;
        m340Var.H1 = i409 ^ i421;
        m340Var.X1 = (i339 | i420) ^ i411;
        m340Var.E1 = i339 ^ i421;
        m340Var.U0 = i409 ^ i341;
        m340Var.G = ((i109 & (~((i403 & (~i399)) ^ i236))) ^ (i407 ^ i408)) ^ i351;
        int i422 = (i397 ^ (i403 & (~i227))) ^ i233;
        int i423 = ((((i403 & i230) ^ (i218 ^ i234)) ^ i404) ^ i405) ^ i88;
        m340Var.c0 = i423;
        int i424 = i238 ^ i231;
        int i425 = i205 ^ i220;
        int i426 = i214 & i216;
        int i427 = i157 & i159;
        m340Var.N1 = i423 & (~i279);
        m340Var.Y = (i422 ^ (i109 & (~(((i403 & i425) ^ i424) ^ i226)))) ^ m340Var.Y;
        int i428 = (i402 ^ (((i378 ^ (i166 & (i388 ^ i352))) ^ i387) | i164)) ^ m340Var.b;
        m340Var.b = i428;
        int i429 = ~i428;
        int i430 = i213 & i429;
        m340Var.L0 = i430 ^ i212;
        int i431 = i430 & i228;
        int i432 = i157 ^ i428;
        m340Var.c1 = i432;
        int i433 = i78 | i432;
        m340Var.w1 = i203 & (i432 ^ i158);
        int i434 = (i432 & i159) ^ i432;
        m340Var.R0 = i215 & (~(i434 ^ i204));
        m340Var.U1 = i432 ^ i78;
        int i435 = i428 ^ i221;
        int i436 = i157 & i428;
        int i437 = i215 & ((i434 & i203) ^ i436);
        int i438 = i203 | (i436 ^ i78);
        int i439 = i427 ^ i436;
        m340Var.S1 = i439 & i264 & i215;
        m340Var.s1 = i203 & (~i439);
        m340Var.a2 = (~i436) & i428;
        m340Var.R1 = i157 ^ (i436 & i159);
        int i440 = i212 | i428;
        m340Var.b2 = i215 & (~(i430 ^ i440));
        int i441 = i428 | i213;
        m340Var.Y1 = i441;
        int i442 = i213 ^ (i212 | i441);
        int i443 = i441 & i228;
        m340Var.Z1 = i430 ^ i443;
        m340Var.I1 = i443;
        int i444 = ~i213;
        int i445 = i441 & i444;
        m340Var.s0 = i215 | i445;
        int i446 = i215 & (~(i212 | i445));
        int i447 = i428 & i228;
        m340Var.C1 = i447;
        m340Var.f1 = i446 ^ i447;
        int i448 = i428 & i444;
        m340Var.N0 = i448;
        int i449 = i448 & i228;
        int i450 = i445 ^ i449;
        m340Var.v0 = i215 | i450;
        int i451 = ~i347;
        m340Var.P1 = (i450 ^ i222) & i451;
        m340Var.F1 = i449;
        int i452 = i78 | i428;
        m340Var.m0 = (i447 ^ (i440 & i216)) | i347;
        m340Var.u0 = (i347 | ((i431 ^ i441) ^ (i215 | i440))) ^ (i426 ^ i435);
        int i453 = i428 & (~i157);
        int i454 = i203 & (~(i453 ^ i433));
        int i455 = i428 & i159;
        int i456 = ((i453 ^ i455) & i203) ^ i436;
        m340Var.V0 = i2 & (~(i456 ^ i437));
        m340Var.H0 = (i442 ^ (i215 | (i445 ^ i447))) & i451;
        m340Var.p0 = i452;
        int i457 = i432 ^ i452;
        m340Var.V1 = i2 & (~(i456 ^ ((i454 ^ i457) & i216)));
        m340Var.n = (i457 ^ i438) ^ i215;
        m340Var.e2 = i455;
        int i458 = i157 | i428;
        m340Var.r1 = i458;
        m340Var.M0 = i215 & (~(((i452 ^ i458) & i264) ^ i436));
        m340Var.q1 = i458 & i429;
    }

    @Override // defpackage.zv50
    public void g(int i, long j, String str) {
        ((rc2) this.c).w(i, System.currentTimeMillis() - j, null, null, str);
    }

    @Override // defpackage.spi
    public /* synthetic */ void h(Object obj) {
        ((v8j) obj).onLocationResult((LocationResult) this.c);
    }

    @Override // defpackage.lg60
    public void i(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((ax60) this.c).M(str, i, th, bArr, map);
    }

    @Override // defpackage.lo50
    public /* bridge */ /* synthetic */ lpi j(ne20 ne20Var, ko50 ko50Var) {
        return v(ne20Var, ko50Var, null);
    }

    @Override // defpackage.lo50
    public Object k() {
        l050 l050Var;
        synchronized (this) {
            l050Var = (l050) this.c;
        }
        return l050Var;
    }

    public void l() {
        ((WebSettingsBoundaryInterface) this.c).setAlgorithmicDarkeningAllowed(true);
    }

    public void m() {
        ((WebSettingsBoundaryInterface) this.c).setForceDark(2);
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        zg50 zg50Var = (zg50) mh1Var;
        PendingIntent pendingIntent = (PendingIntent) this.c;
        zg50Var.getClass();
        if (!zg50Var.b(ov60.f)) {
            ((d270) zg50Var.getService()).a4(new zzeh(2, null, null, null, pendingIntent, new w850((Boolean) null, heyVar), null));
            return;
        }
        d270 d270Var = (d270) zg50Var.getService();
        zzed zzedVarZ = zzed.Z(pendingIntent);
        u650 u650Var = new u650(null, heyVar);
        Parcel parcelE1 = d270Var.E1();
        rq40.b(parcelE1, zzedVarZ);
        parcelE1.writeStrongBinder(u650Var);
        d270Var.n3(89, parcelE1);
    }

    @Override // defpackage.zt40
    public void o(int i, boolean z, String str, String str2) {
        ((e840) this.c).c();
    }

    public void p() {
        ((WebSettingsBoundaryInterface) this.c).setForceDarkBehavior(1);
    }

    public void r() {
        ((WebSettingsBoundaryInterface) this.c).setPaymentRequestEnabled(true);
    }

    public JSONObject t(View view) {
        bu50 bu50Var;
        JSONObject jSONObjectA = yu50.a(0, 0, 0, 0);
        UiModeManager uiModeManager = ml60.c;
        if (uiModeManager != null) {
            int currentModeType = uiModeManager.getCurrentModeType();
            if (currentModeType != 1) {
                bu50Var = currentModeType != 4 ? bu50.OTHER : bu50.CTV;
            } else {
                bu50Var = bu50.MOBILE;
            }
        } else {
            bu50Var = bu50.OTHER;
        }
        byte b = bu50Var != bu50.CTV ? (byte) 2 : av50.a;
        int i = b - 1;
        if (b == 0) {
            throw null;
        }
        try {
            jSONObjectA.put("noOutputDevice", i == 0);
            return jSONObjectA;
        } catch (JSONException e) {
            zu50.a("Error with setting output device status", e);
            return jSONObjectA;
        }
    }

    public void u(int i, Object obj, qu60 qu60Var) throws zzjc$zzb {
        rp60 rp60Var = (rp60) this.c;
        rp60Var.o(i, 3);
        qu60Var.h((vn60) obj, rp60Var.a);
        rp60Var.o(i, 4);
    }

    public synchronized lpi v(ne20 ne20Var, ko50 ko50Var, l050 l050Var) {
        nz40 nz40VarG;
        try {
            if (l050Var != null) {
                this.c = l050Var;
            } else {
                l050Var = (l050) ko50Var.i((jo50) ne20Var.d).c();
                this.c = l050Var;
            }
            nz40VarG = l050Var.g();
        } catch (Throwable th) {
            throw th;
        }
        return nz40VarG.a(nz40VarG.b());
    }

    public void w(int i, Object obj, qu60 qu60Var) throws zzjc$zzb {
        rp60 rp60Var = (rp60) this.c;
        vn60 vn60Var = (vn60) obj;
        rp60Var.o(i, 2);
        rp60Var.n(vn60Var.a(qu60Var));
        qu60Var.h(vn60Var, rp60Var.a);
    }

    public void x(IBinder iBinder) {
        tz50 tz50Var;
        synchronized (((HashMap) this.c)) {
            if (iBinder == null) {
                tz50Var = null;
            } else {
                try {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
                    tz50Var = iInterfaceQueryLocalInterface instanceof tz50 ? (tz50) iInterfaceQueryLocalInterface : new tz50(iBinder);
                } catch (Throwable th) {
                    throw th;
                }
            }
            bp60 bp60Var = new bp60();
            for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                vq60 vq60Var = (vq60) entry.getValue();
                try {
                    zzf zzfVar = new zzf(vq60Var);
                    Parcel parcelE1 = tz50Var.E1();
                    int i = vq40.a;
                    parcelE1.writeStrongBinder(bp60Var);
                    vq40.c(parcelE1, zzfVar);
                    tz50Var.i1(16, parcelE1);
                    if (Log.isLoggable("WearableClient", 3)) {
                        Log.d("WearableClient", "onPostInitHandler: added: " + String.valueOf(entry.getKey()) + "/" + String.valueOf(vq60Var));
                    }
                } catch (RemoteException unused) {
                    Log.w("WearableClient", "onPostInitHandler: Didn't add: " + String.valueOf(entry.getKey()) + "/" + String.valueOf(vq60Var));
                }
            }
        }
    }

    public void y(int i, Object obj, le50 le50Var) throws zzbn {
        qh40 qh40Var = (qh40) this.c;
        qh40Var.i(i, 3);
        le50Var.f((v140) obj, qh40Var.a);
        qh40Var.i(i, 4);
    }

    public void z(int i, Object obj, xi60 xi60Var) {
        hh60 hh60Var = (hh60) this.c;
        hh60Var.q(i, 3);
        xi60Var.e((rg60) obj, hh60Var.a);
        hh60Var.q(i, 4);
    }

    @Override // defpackage.spi
    public void q() {
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        cf50.e((SQLiteDatabase) obj, (g370) this.c);
        return null;
    }

    public w030(SharedPreferences sharedPreferences) {
        this.b = (byte) 1;
        sharedPreferences.getClass();
        this.c = sharedPreferences;
    }

    public /* synthetic */ w030(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public /* synthetic */ w030(gu60 gu60Var, r270 r270Var, w270 w270Var, IOException iOException, boolean z) {
        this.b = (byte) 26;
        this.c = iOException;
    }

    public w030() {
        this.b = (byte) 21;
        this.c = new HashMap();
    }

    public w030(ByteBuffer byteBuffer) {
        this.b = (byte) 3;
        this.c = byteBuffer.slice();
    }

    public w030(qh40 qh40Var) {
        this.b = (byte) 7;
        Charset charset = ly40.a;
        this.c = qh40Var;
        qh40Var.a = this;
    }

    public /* synthetic */ w030(byte b) {
        this.b = b;
    }

    public w030(ic50 ic50Var, LocationResult locationResult) {
        this.b = HttpConstants.CR;
        this.c = locationResult;
    }

    public w030(hh60 hh60Var) {
        this.b = (byte) 22;
        Charset charset = ai60.a;
        this.c = hh60Var;
        hh60Var.a = this;
    }

    public w030(rp60 rp60Var) {
        this.b = (byte) 25;
        Charset charset = hr60.a;
        this.c = rp60Var;
        rp60Var.a = this;
    }

    @Override // defpackage.xz30
    public long b() {
        return ((ByteBuffer) this.c).capacity();
    }

    @Override // defpackage.bz40
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public zf50 mo666b() throws zzfaw {
        try {
            return ((oq50) this.c).a.h();
        } catch (Throwable th) {
            throw new zzfaw(th);
        }
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        return (z570) this.c;
    }
}
