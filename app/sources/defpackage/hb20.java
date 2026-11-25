package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hb20 {
    public static final Pattern a = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static hb20 b;

    public hb20(dwx dwxVar) {
    }

    public final boolean a(ju2 ju2Var) {
        return TextUtils.isEmpty(ju2Var.c) || ju2Var.f + ju2Var.e < (System.currentTimeMillis() / 1000) + 3600;
    }
}
