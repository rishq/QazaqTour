package defpackage;

import android.content.Context;
import com.alltrails.alltrails.util.photos.PhotoUrlUtilInvalidMapIdException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class obq {
    public static final ydg a = new ydg(414, 200);
    public static final ydg b = new ydg(640, 640);
    public static final ydg c = new ydg(250, 250);

    public static String a(pd00 pd00Var, Context context) {
        if (pd00Var.getRemoteId() == 0) {
            return "";
        }
        long remoteId = pd00Var.getRemoteId();
        zdg zdgVar = zdg.c;
        ri1.a.getClass();
        return b(remoteId, zdgVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
    }

    public static String b(long j, leg legVar, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("photos/");
        sb.append(j);
        sb.append("/image?size=");
        return u.q(sb, legVar.a, "&key=", str2);
    }

    public static String c(pd00 pd00Var, Context context) {
        if (pd00Var == null || pd00Var.getRemoteId() == 0) {
            return null;
        }
        long remoteId = pd00Var.getRemoteId();
        beg begVar = beg.c;
        ri1.a.getClass();
        return b(remoteId, begVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
    }

    public static String d(long j, Context context) {
        heg hegVar = heg.c;
        ri1.a.getClass();
        String strA = ri1.a(context);
        String strA2 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
        if (j <= 0) {
            y.d(new PhotoUrlUtilInvalidMapIdException(d6e.i(j, "Invalid map ID of ")));
            return "";
        }
        StringBuilder sb = new StringBuilder(strA);
        sb.append("maps/");
        sb.append(j);
        sb.append("/profile_photo?scale=2&size=small&static_map_size=");
        return u.q(sb, a.a, "&key=", strA2);
    }

    public static String e(long j, Context context) {
        feg fegVar = feg.c;
        ri1.a.getClass();
        return j(j, fegVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
    }

    public static String f(Context context, Long l) {
        ri1.a.getClass();
        return h(l, a, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), 2);
    }

    public static String g(Long l, leg legVar, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("v4/trails/");
        sb.append(l);
        sb.append("/static_map?scale=2&size=");
        return u.q(sb, legVar.a, "&key=", str2);
    }

    public static String h(Long l, leg legVar, String str, String str2, int i) {
        if (l.longValue() <= 0) {
            y.d(new PhotoUrlUtilInvalidMapIdException("Invalid map ID of " + l));
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("v4/maps/");
        sb.append(l);
        sb.append("/static_map?scale=");
        sb.append(i);
        sb.append("&size=");
        return u.q(sb, legVar.a, "&key=", str2);
    }

    public static String i(Context context, Long l) {
        ri1.a.getClass();
        return h(l, b, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), 1);
    }

    public static String j(long j, leg legVar, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("trails/");
        sb.append(j);
        sb.append("/profile_photo?size=");
        return rr4.r(sb, legVar.a, "&key=", str2, "&show_placeholder=no&show_static_map=no");
    }
}
