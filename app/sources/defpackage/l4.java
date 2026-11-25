package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class l4 extends g4 implements SortedSet {
    public final /* synthetic */ wfl e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(wfl wflVar, SortedMap sortedMap) {
        super(wflVar, sortedMap);
        this.e = wflVar;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.c;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return d().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new l4(this.e, d().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return d().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new l4(this.e, d().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new l4(this.e, d().tailMap(obj));
    }
}
