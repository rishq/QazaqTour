package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.net.URI;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x3d extends uup {
    public static final b71 c = b71.d();
    public final oym a;
    public final Context b;

    public x3d(oym oymVar, Context context) {
        this.b = context;
        this.a = oymVar;
    }

    @Override // defpackage.uup
    public final boolean a() {
        URI uriCreate;
        oym oymVar = this.a;
        String strI = oymVar.I();
        boolean zIsEmpty = strI == null ? true : strI.trim().isEmpty();
        b71 b71Var = c;
        if (zIsEmpty) {
            b71Var.f("URL is missing:" + oymVar.I());
            return false;
        }
        String strI2 = oymVar.I();
        if (strI2 == null) {
            uriCreate = null;
        } else {
            try {
                uriCreate = URI.create(strI2);
            } catch (IllegalArgumentException | IllegalStateException e) {
                b71Var.g("getResultUrl throws exception %s", e.getMessage());
                uriCreate = null;
            }
        }
        if (uriCreate == null) {
            b71Var.f("URL cannot be parsed");
            return false;
        }
        Context context = this.b;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
        if (identifier != 0) {
            b71.d().a("Detected domain allowlist, only allowlisted domains will be measured.");
            if (lpy.b == null) {
                lpy.b = resources.getStringArray(identifier);
            }
            String host = uriCreate.getHost();
            if (host != null) {
                String[] strArr = lpy.b;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        b71Var.f("URL fails allowlist rule: " + uriCreate);
                        return false;
                    }
                    if (host.contains(strArr[i])) {
                        break;
                    }
                    i++;
                }
            }
        }
        String host2 = uriCreate.getHost();
        if (host2 == null || host2.trim().isEmpty() || host2.length() > 255) {
            b71Var.f("URL host is null or invalid");
            return false;
        }
        String scheme = uriCreate.getScheme();
        if (scheme == null || (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme))) {
            b71Var.f("URL scheme is null or invalid");
            return false;
        }
        if (uriCreate.getUserInfo() != null) {
            b71Var.f("URL user info is null");
            return false;
        }
        int port = uriCreate.getPort();
        if (port != -1 && port <= 0) {
            b71Var.f("URL port is less than or equal to 0");
            return false;
        }
        mym mymVarA = oymVar.K() ? oymVar.A() : null;
        if (mymVarA == null || mymVarA == mym.HTTP_METHOD_UNKNOWN) {
            b71Var.f("HTTP Method is null or invalid: " + oymVar.A());
            return false;
        }
        if (oymVar.L() && oymVar.B() <= 0) {
            b71Var.f("HTTP ResponseCode is a negative value:" + oymVar.B());
            return false;
        }
        if (oymVar.M() && oymVar.D() < 0) {
            b71Var.f("Request Payload is a negative value:" + oymVar.D());
            return false;
        }
        if (oymVar.N() && oymVar.E() < 0) {
            b71Var.f("Response Payload is a negative value:" + oymVar.E());
            return false;
        }
        if (!oymVar.J() || oymVar.y() <= 0) {
            b71Var.f("Start time of the request is null, or zero, or a negative value:" + oymVar.y());
            return false;
        }
        if (oymVar.O() && oymVar.F() < 0) {
            b71Var.f("Time to complete the request is a negative value:" + oymVar.F());
            return false;
        }
        if (oymVar.Q() && oymVar.H() < 0) {
            b71Var.f("Time from the start of the request to the start of the response is null or a negative value:" + oymVar.H());
            return false;
        }
        if (!oymVar.P() || oymVar.G() <= 0) {
            b71Var.f("Time from the start of the request to the end of the response is null, negative or zero:" + oymVar.G());
            return false;
        }
        if (oymVar.L()) {
            return true;
        }
        b71Var.f("Did not receive a HTTP Response Code");
        return false;
    }
}
