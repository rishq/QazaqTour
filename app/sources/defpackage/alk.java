package defpackage;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class alk implements MatchResult {
    public final Matcher a;
    public final CharSequence b;
    public final zkk c;
    public ykk d;

    public alk(Matcher matcher, CharSequence charSequence) {
        matcher.getClass();
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new zkk(this);
    }

    @Override // kotlin.text.MatchResult
    public final /* bridge */ swf a() {
        return q2j.N(this);
    }

    @Override // kotlin.text.MatchResult
    public final List b() {
        ykk ykkVar = this.d;
        if (ykkVar != null) {
            return ykkVar;
        }
        ykk ykkVar2 = new ykk(this);
        this.d = ykkVar2;
        return ykkVar2;
    }

    @Override // kotlin.text.MatchResult
    public final IntRange c() {
        Matcher matcher = this.a;
        return ixr.l(matcher.start(), matcher.end());
    }

    @Override // kotlin.text.MatchResult
    public final zkk d() {
        return this.c;
    }

    @Override // kotlin.text.MatchResult
    public final String getValue() {
        String strGroup = this.a.group();
        strGroup.getClass();
        return strGroup;
    }

    @Override // kotlin.text.MatchResult
    public final alk next() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        if (matcher2.find(iEnd)) {
            return new alk(matcher2, charSequence);
        }
        return null;
    }
}
