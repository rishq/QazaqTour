package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zkk extends x1 {
    public final /* synthetic */ alk b;

    public zkk(alk alkVar) {
        this.b = alkVar;
    }

    @Override // defpackage.x1, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof MatchGroup) {
            return super.contains((MatchGroup) obj);
        }
        return false;
    }

    @Override // defpackage.x1
    public final int d() {
        return this.b.a.groupCount() + 1;
    }

    public final MatchGroup f(int i) {
        Matcher matcher = this.b.a;
        IntRange intRangeL = ixr.l(matcher.start(i), matcher.end(i));
        if (intRangeL.b < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new MatchGroup(strGroup, intRangeL);
    }

    @Override // defpackage.x1, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new wo00(zlv.o(new rz4(iz4.h(this), (byte) 0), new qyj((Object) this, (byte) 7)));
    }
}
