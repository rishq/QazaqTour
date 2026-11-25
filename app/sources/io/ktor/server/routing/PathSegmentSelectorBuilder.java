package io.ktor.server.routing;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import defpackage.k530;
import defpackage.sdx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/server/routing/PathSegmentSelectorBuilder;", "", "<init>", "()V", "", "value", "Lio/ktor/server/routing/RouteSelector;", "parseParameter", "(Ljava/lang/String;)Lio/ktor/server/routing/RouteSelector;", "parseConstant", "parseName", "(Ljava/lang/String;)Ljava/lang/String;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PathSegmentSelectorBuilder {
    public static final PathSegmentSelectorBuilder INSTANCE = new PathSegmentSelectorBuilder();

    private PathSegmentSelectorBuilder() {
    }

    public final RouteSelector parseConstant(String value) {
        value.getClass();
        return Intrinsics.f(value, "*") ? PathSegmentWildcardRouteSelector.INSTANCE : new PathSegmentConstantRouteSelector(value);
    }

    public final String parseName(String value) {
        value.getClass();
        String strSubstring = value.substring(StringsKt.m0(CoreConstants.CURLY_LEFT, value, "").length() + 1, (value.length() - StringsKt.k0(CoreConstants.CURLY_RIGHT, value, "").length()) - 1);
        if (c.m(strSubstring, CallerData.NA, false)) {
            return sdx.F(1, strSubstring);
        }
        return c.m(strSubstring, "...", false) ? sdx.F(3, strSubstring) : strSubstring;
    }

    public final RouteSelector parseParameter(String value) {
        value.getClass();
        int iQ = StringsKt.Q(value, CoreConstants.CURLY_LEFT, 0, 6);
        int iU = StringsKt.U(value, CoreConstants.CURLY_RIGHT, 0, 6);
        String strSubstring = iQ == 0 ? null : value.substring(0, iQ);
        String strSubstring2 = iU == value.length() - 1 ? null : value.substring(iU + 1);
        String strSubstring3 = value.substring(iQ + 1, iU);
        if (c.m(strSubstring3, CallerData.NA, false)) {
            return new PathSegmentOptionalParameterRouteSelector(sdx.F(1, strSubstring3), strSubstring, strSubstring2);
        }
        if (!c.m(strSubstring3, "...", false)) {
            return new PathSegmentParameterRouteSelector(strSubstring3, strSubstring, strSubstring2);
        }
        if (strSubstring2 != null && strSubstring2.length() != 0) {
            k530.l("Suffix after tailcard is not supported");
            return null;
        }
        String strF = sdx.F(3, strSubstring3);
        if (strSubstring == null) {
            strSubstring = "";
        }
        return new PathSegmentTailcardRouteSelector(strF, strSubstring);
    }
}
