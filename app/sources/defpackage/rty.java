package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rty extends tty {
    public static final Pattern c = Pattern.compile("(\\$\\d+)+$");
    public final List b = iz4.j(uty.class.getName(), sty.class.getName(), tty.class.getName(), rty.class.getName());

    @Override // defpackage.tty
    public final String e() {
        String strE = super.e();
        if (strE != null) {
            return strE;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        stackTrace.getClass();
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (!this.b.contains(stackTraceElement.getClassName())) {
                String className = stackTraceElement.getClassName();
                className.getClass();
                String strK0 = StringsKt.k0(CoreConstants.DOT, className, className);
                Matcher matcher = c.matcher(strK0);
                if (!matcher.find()) {
                    return strK0;
                }
                String strReplaceAll = matcher.replaceAll("");
                strReplaceAll.getClass();
                return strReplaceAll;
            }
        }
        wg3.r("Array contains no element matching the predicate.");
        return null;
    }
}
