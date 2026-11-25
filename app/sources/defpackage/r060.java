package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class r060 extends f4 implements SortedMap {
    public SortedSet g;
    public final /* synthetic */ c260 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r060(c260 c260Var, SortedMap sortedMap) {
        super(c260Var, sortedMap, (byte) 1);
        this.h = c260Var;
    }

    public SortedMap c() {
        return (SortedMap) this.c;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return c().comparator();
    }

    public SortedSet e() {
        return new s060(this.h, c());
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return c().firstKey();
    }

    @Override // defpackage.f4, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.g;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetE = e();
        this.g = sortedSetE;
        return sortedSetE;
    }

    public SortedMap headMap(Object obj) {
        return new r060(this.h, c().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return c().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new r060(this.h, c().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new r060(this.h, c().tailMap(obj));
    }
}
