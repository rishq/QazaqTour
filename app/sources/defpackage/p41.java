package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p41 extends unh implements Function0 {
    public static final p41 A;
    public static final p41 B;
    public static final p41 C;
    public static final p41 D;
    public static final p41 E;
    public static final p41 F;
    public static final p41 G;
    public static final p41 H;
    public static final p41 I;
    public static final p41 J;
    public static final p41 K;
    public static final p41 L;
    public static final p41 i;
    public static final p41 j;
    public static final p41 k;
    public static final p41 l;
    public static final p41 m;
    public static final p41 n;
    public static final p41 o;
    public static final p41 p;
    public static final p41 q;
    public static final p41 r;
    public static final p41 s;
    public static final p41 t;
    public static final p41 u;
    public static final p41 v;
    public static final p41 w;
    public static final p41 x;
    public static final p41 y;
    public static final p41 z;
    public final /* synthetic */ byte h;

    static {
        int i2 = 0;
        i = new p41(i2, (byte) 0);
        j = new p41(i2, (byte) 1);
        k = new p41(i2, (byte) 2);
        l = new p41(i2, (byte) 3);
        m = new p41(i2, (byte) 4);
        n = new p41(i2, (byte) 5);
        o = new p41(i2, (byte) 6);
        p = new p41(i2, (byte) 7);
        q = new p41(i2, (byte) 8);
        r = new p41(i2, (byte) 9);
        s = new p41(i2, (byte) 10);
        t = new p41(i2, (byte) 11);
        u = new p41(i2, (byte) 12);
        v = new p41(i2, HttpConstants.CR);
        w = new p41(i2, (byte) 14);
        x = new p41(i2, (byte) 15);
        y = new p41(i2, (byte) 16);
        z = new p41(i2, (byte) 17);
        A = new p41(i2, (byte) 18);
        B = new p41(i2, (byte) 19);
        C = new p41(i2, (byte) 20);
        D = new p41(i2, (byte) 21);
        E = new p41(i2, (byte) 22);
        F = new p41(i2, (byte) 23);
        G = new p41(i2, (byte) 24);
        H = new p41(i2, (byte) 25);
        I = new p41(i2, (byte) 26);
        J = new p41(i2, (byte) 27);
        K = new p41(i2, (byte) 28);
        L = new p41(i2, (byte) 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p41(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Choreographer choreographer;
        switch (this.h) {
            case 0:
                AndroidCompositionLocals_androidKt.a("LocalConfiguration");
                throw null;
            case 1:
                AndroidCompositionLocals_androidKt.a("LocalContext");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.a("LocalImageVectorCache");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.a("LocalView");
                throw null;
            case 4:
                return new jgj();
            case 5:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    pi9 pi9Var = pi9.a;
                    choreographer = (Choreographer) gn1.U(boj.a, new x91((byte) 0));
                }
                aa1 aa1Var = new aa1(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return aa1Var.plus(aa1Var.k);
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return new bvh(2);
            case 10:
            case 11:
                return null;
            case 12:
                lm5.b("LocalAutofillTree");
                throw null;
            case 13:
                lm5.b("LocalClipboardManager");
                throw null;
            case 14:
                lm5.b("LocalDensity");
                throw null;
            case 15:
                lm5.b("LocalFocusManager");
                throw null;
            case 16:
                lm5.b("LocalFontFamilyResolver");
                throw null;
            case 17:
                lm5.b("LocalFontLoader");
                throw null;
            case 18:
                lm5.b("LocalHapticFeedback");
                throw null;
            case 19:
                lm5.b("LocalInputManager");
                throw null;
            case 20:
                lm5.b("LocalLayoutDirection");
                throw null;
            case 21:
            case 22:
            case 23:
                return null;
            case 24:
                lm5.b("LocalTextToolbar");
                throw null;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                lm5.b("LocalUriHandler");
                throw null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                lm5.b("LocalViewConfiguration");
                throw null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                lm5.b("LocalWindowInfo");
                throw null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new Handler(wje.j.getLooper());
            default:
                return Boolean.FALSE;
        }
    }
}
