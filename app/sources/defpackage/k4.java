package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class k4 extends f4 implements SortedMap {
    public SortedSet g;
    public final /* synthetic */ wfl h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(wfl wflVar, SortedMap sortedMap) {
        super(wflVar, sortedMap, (byte) 0);
        this.h = wflVar;
    }

    public SortedSet c() {
        return new l4(this.h, g());
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return g().comparator();
    }

    @Override // defpackage.f4, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.g;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetC = c();
        this.g = sortedSetC;
        return sortedSetC;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return g().firstKey();
    }

    public SortedMap g() {
        return (SortedMap) this.c;
    }

    public SortedMap headMap(Object obj) {
        return new k4(this.h, g().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return g().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new k4(this.h, g().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new k4(this.h, g().tailMap(obj));
    }
}
