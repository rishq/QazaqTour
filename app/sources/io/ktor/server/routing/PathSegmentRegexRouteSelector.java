package io.ktor.server.routing;

import ch.qos.logback.core.CoreConstants;
import defpackage.alk;
import defpackage.bie;
import defpackage.ykk;
import defpackage.zkk;
import io.ktor.http.Parameters;
import io.ktor.http.ParametersBuilder;
import io.ktor.http.ParametersKt;
import io.ktor.util.PlatformUtils;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0018"}, d2 = {"Lio/ktor/server/routing/PathSegmentRegexRouteSelector;", "Lio/ktor/server/routing/RouteSelector;", "Lkotlin/text/Regex;", "regex", "<init>", "(Lkotlin/text/Regex;)V", "Lio/ktor/server/routing/RoutingResolveContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "segmentIndex", "Lio/ktor/server/routing/RouteSelectorEvaluation;", "evaluate", "(Lio/ktor/server/routing/RoutingResolveContext;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/text/MatchResult;", "result", "lastSlashPosition", "", "prefix", "countSegments", "(Lkotlin/text/MatchResult;ILjava/lang/String;)I", "toString", "()Ljava/lang/String;", "Lkotlin/text/Regex;", "Companion", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PathSegmentRegexRouteSelector extends RouteSelector {
    private static final Regex GROUP_NAME_MATCHER;
    private final Regex regex;

    static {
        GROUP_NAME_MATCHER = PlatformUtils.INSTANCE.getIS_JS() ? new Regex("(^|[^\\\\])\\(\\?<(\\p{L}[\\p{L}\\p{N}]*)>(.*?[^\\\\])?\\)") : new Regex("(^|[^\\\\])\\(\\?<(\\p{Alpha}\\p{Alnum}*)>(.*?[^\\\\])?\\)");
    }

    public PathSegmentRegexRouteSelector(Regex regex) {
        regex.getClass();
        this.regex = regex;
    }

    private final int countSegments(MatchResult result, int lastSlashPosition, String prefix) {
        String value = result.getValue();
        String strSubstring = value.substring(0, lastSlashPosition);
        int i = 0;
        for (int i2 = 0; i2 < strSubstring.length(); i2++) {
            if (strSubstring.charAt(i2) == '/') {
                i++;
            }
        }
        return Intrinsics.f(prefix, "/") ? i : i + 1;
    }

    @Override // io.ktor.server.routing.RouteSelector
    public Object evaluate(RoutingResolveContext routingResolveContext, int i, Continuation<? super RouteSelectorEvaluation> continuation) {
        int iCountSegments;
        MatchGroup matchGroup;
        String str;
        String str2 = (StringsKt.g0(this.regex.d(), '/') || c.t(this.regex.d(), "\\/", false)) ? "/" : "";
        String strB0 = CollectionsKt.b0(CollectionsKt.Q(i, routingResolveContext.getSegments()), "/", str2, (StringsKt.N(this.regex.d(), '/') && IgnoreTrailingSlashKt.getIgnoreTrailingSlash(routingResolveContext.getCall())) ? "/" : "", null, 56);
        alk alkVarB = Regex.b(this.regex, strB0);
        if (alkVarB == null) {
            return RouteSelectorEvaluation.INSTANCE.getFailed();
        }
        int length = alkVarB.getValue().length();
        if (strB0.length() == length) {
            iCountSegments = routingResolveContext.getSegments().size() - i;
        } else {
            if (strB0.charAt(length) != '/') {
                if (length >= 1) {
                    int i2 = length - 1;
                    if (strB0.charAt(i2) == '/') {
                        iCountSegments = countSegments(alkVarB, i2, str2);
                    }
                }
                return RouteSelectorEvaluation.INSTANCE.getFailed();
            }
            iCountSegments = countSegments(alkVarB, length, str2);
        }
        zkk zkkVar = alkVarB.c;
        Parameters.Companion companion = Parameters.INSTANCE;
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        bie bieVar = new bie(Regex.c(GROUP_NAME_MATCHER, this.regex.d()));
        while (bieVar.hasNext()) {
            String str3 = (String) ((ykk) ((alk) ((MatchResult) bieVar.next()).a().c).b()).get(2);
            str3.getClass();
            Matcher matcher = zkkVar.b.a;
            matcher.getClass();
            int iStart = matcher.start(str3);
            IntRange intRange = new IntRange(iStart, matcher.end(str3) - 1, 1);
            if (iStart >= 0) {
                String strGroup = matcher.group(str3);
                strGroup.getClass();
                matchGroup = new MatchGroup(strGroup, intRange);
            } else {
                matchGroup = null;
            }
            if (matchGroup == null || (str = matchGroup.a) == null) {
                str = "";
            }
            parametersBuilderParametersBuilder$default.append(str3, str);
        }
        return new RouteSelectorEvaluation.Success(1.0d, parametersBuilderParametersBuilder$default.build(), iCountSegments);
    }

    public String toString() {
        return "Regex(" + this.regex.d() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
