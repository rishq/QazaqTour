package defpackage;

import android.net.Uri;
import ch.qos.logback.classic.Level;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yde {
    public final bo6 a;
    public final wde b;
    public final ofy c;
    public final aa9 d;

    public yde(bo6 bo6Var, wde wdeVar, ofy ofyVar, aa9 aa9Var) {
        wdeVar.getClass();
        ofyVar.getClass();
        this.a = bo6Var;
        this.b = wdeVar;
        this.c = ofyVar;
        this.d = aa9Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(String str, String str2, Function0 function0, Function1 function1, yk6 yk6Var) {
        xde xdeVar;
        Unit unit;
        Function1 function2;
        Object obj;
        Function1 function3;
        Function0 function4;
        ofy ofyVar;
        String str3 = str;
        String str4 = str2;
        if (yk6Var instanceof xde) {
            xdeVar = (xde) yk6Var;
            int i = xdeVar.n;
            if ((i & Level.ALL_INT) != 0) {
                xdeVar.n = i - Level.ALL_INT;
            } else {
                xdeVar = new xde(this, yk6Var);
            }
        } else {
            xdeVar = new xde(this, yk6Var);
        }
        Object obj2 = xdeVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xdeVar.n;
        aa9 aa9Var = this.d;
        if (i2 == 0) {
            hzg.W(obj2);
            unit = null;
            Object[] objArr = 0;
            gdq gdqVar = str4 != null ? new gdq(str4) : null;
            nfn nfnVar = str3 != null ? new nfn(str3) : null;
            if (gdqVar == null || nfnVar == null) {
                function2 = function1;
            } else {
                String str5 = nfnVar.a;
                String str6 = gdqVar.a;
                xdeVar.h = str3;
                xdeVar.i = str4;
                xdeVar.j = (v4e) function0;
                xdeVar.k = function1;
                xdeVar.n = 1;
                wde wdeVar = this.b;
                Object objK0 = ln1.K0(wdeVar.a, new ude(wdeVar, str5, str6, objArr == true ? 1 : 0, (byte) 1), xdeVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                obj = objK0;
                function3 = function1;
                function4 = function0;
            }
            if (unit == null) {
                ofyVar = this.c;
                if (str4 == null) {
                    tfj.k(ofyVar.a(), "GarminOAuth2Actions", "Received OAuth2 response without PKCE params set", null, null, null, 28);
                    aee aeeVar = aee.MissingParams;
                    aa9Var.c(iy5.Garmin, true);
                    function2.invoke(aeeVar);
                } else if (str3 == null) {
                    tfj.k(ofyVar.a(), "GarminOAuth2Actions", "Received null code from Garmin response", null, null, null, 28);
                    aee aeeVar2 = aee.MissingParams;
                    aa9Var.c(iy5.Garmin, true);
                    function2.invoke(aeeVar2);
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Function1 function5 = xdeVar.k;
        Function0 function6 = (Function0) xdeVar.j;
        String str7 = xdeVar.i;
        String str8 = xdeVar.h;
        hzg.W(obj2);
        function3 = function5;
        str3 = str8;
        function4 = function6;
        str4 = str7;
        obj = obj2;
        lde ldeVar = (lde) obj;
        if (ldeVar != null) {
            if (ldeVar instanceof kde) {
                aa9Var.b(iy5.Garmin, true, Boolean.TRUE);
                function4.invoke();
            } else if (ldeVar instanceof jde) {
                aee aeeVar3 = ((jde) ldeVar).a;
                aa9Var.c(iy5.Garmin, true);
                function3.invoke(aeeVar3);
            }
            unit = Unit.a;
            function2 = function3;
            if (unit == null) {
                ofyVar = this.c;
                if (str4 == null) {
                    tfj.k(ofyVar.a(), "GarminOAuth2Actions", "Received OAuth2 response without PKCE params set", null, null, null, 28);
                    aee aeeVar4 = aee.MissingParams;
                    aa9Var.c(iy5.Garmin, true);
                    function2.invoke(aeeVar4);
                } else if (str3 == null) {
                    tfj.k(ofyVar.a(), "GarminOAuth2Actions", "Received null code from Garmin response", null, null, null, 28);
                    aee aeeVar5 = aee.MissingParams;
                    aa9Var.c(iy5.Garmin, true);
                    function2.invoke(aeeVar5);
                }
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }

    public final void b(Function2 function2) throws NoSuchAlgorithmException {
        bo6 bo6Var = this.a;
        String strJ = f6j.J(bo6Var);
        Charset charsetForName = Charset.forName("US-ASCII");
        charsetForName.getClass();
        byte[] bytes = strJ.getBytes(charsetForName);
        bytes.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.getClass();
        messageDigest.update(bytes, 0, bytes.length);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bArrDigest);
        strEncodeToString.getClass();
        Uri uri = Uri.parse(bo6Var.b);
        uri.getClass();
        Uri uriBuild = uri.buildUpon().appendQueryParameter("client_id", bo6Var.c).appendQueryParameter("redirect_uri", "https://www.alltrails.com/users/auth/garmin_connect/oauth2/callback").appendQueryParameter("code_challenge", strEncodeToString).appendQueryParameter("code_challenge_method", "S256").appendQueryParameter("response_type", bo6Var.d.getValue()).build();
        uriBuild.getClass();
        String string = uriBuild.toString();
        string.getClass();
        function2.invoke(string, new gdq(strJ));
    }
}
