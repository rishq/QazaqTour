package com.qazaqtour.qazaqtour.track.util;

import defpackage.abz;
import defpackage.jz4;
import defpackage.lci;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\"!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"", "Labz;", "", "Llci;", "getAllLineTimedSegments", "(Ljava/lang/Iterable;)Ljava/util/List;", "allLineTimedSegments", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ExtensionsKt {
    public static final List<lci> getAllLineTimedSegments(Iterable<? extends abz> iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<? extends abz> it = iterable.iterator();
        while (it.hasNext()) {
            List<lci> lineTimedSegments = it.next().getLineTimedSegments();
            if (lineTimedSegments != null) {
                arrayList.add(lineTimedSegments);
            }
        }
        return jz4.r(arrayList);
    }
}
