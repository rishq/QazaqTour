package io.ktor.http;

import defpackage.jz4;
import defpackage.k530;
import defpackage.njj;
import defpackage.w52;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005*\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0005*\b\u0012\u0004\u0012\u00020\t0\u0005H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "rangeSpec", "Lio/ktor/http/RangesSpecifier;", "parseRangesSpecifier", "(Ljava/lang/String;)Lio/ktor/http/RangesSpecifier;", "", "Lio/ktor/http/ContentRange;", "", "contentLength", "Lnjj;", "toLongRanges", "(Ljava/util/List;J)Ljava/util/List;", "mergeRangesKeepOrder", "(Ljava/util/List;)Ljava/util/List;", "ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RangesKt {
    public static final List<njj> mergeRangesKeepOrder(List<njj> list) {
        list.getClass();
        List<njj> listB0 = CollectionsKt.B0(list, new Comparator() { // from class: io.ktor.http.RangesKt$mergeRangesKeepOrder$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Long.valueOf(((njj) t).b).compareTo(Long.valueOf(((njj) t2).b));
            }
        });
        ArrayList arrayList = new ArrayList(list.size());
        for (njj njjVar : listB0) {
            if (arrayList.isEmpty()) {
                arrayList.add(njjVar);
            } else if (((njj) CollectionsKt.d0(arrayList)).c < njjVar.b - 1) {
                arrayList.add(njjVar);
            } else {
                njj njjVar2 = (njj) CollectionsKt.d0(arrayList);
                arrayList.set(arrayList.size() - 1, new njj(njjVar2.b, Math.max(njjVar2.c, njjVar.c)));
            }
        }
        njj[] njjVarArr = new njj[list.size()];
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            njj njjVar3 = (njj) next;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (io.ktor.util.RangesKt.contains(njjVar3, list.get(i))) {
                    njjVarArr[i] = njjVar3;
                    break;
                }
            }
        }
        return w52.v(njjVarArr);
    }

    public static final RangesSpecifier parseRangesSpecifier(String str) {
        ContentRange bounded;
        str.getClass();
        try {
            int iR = StringsKt.R(str, "=", 0, false, 6);
            if (iR != -1) {
                String strSubstring = str.substring(0, iR);
                List<String> listB0 = StringsKt.b0(str.substring(iR + 1), new char[]{','});
                ArrayList arrayList = new ArrayList(jz4.q(10, listB0));
                for (String str2 : listB0) {
                    if (c.t(str2, "-", false)) {
                        bounded = new ContentRange.Suffix(Long.parseLong(StringsKt.Y("-", str2)));
                    } else {
                        int iR2 = StringsKt.R(str2, "-", 0, false, 6);
                        Pair pair = iR2 == -1 ? new Pair("", "") : new Pair(str2.substring(0, iR2), str2.substring(iR2 + 1));
                        String str3 = (String) pair.b;
                        String str4 = (String) pair.c;
                        bounded = str4.length() > 0 ? new ContentRange.Bounded(Long.parseLong(str3), Long.parseLong(str4)) : new ContentRange.TailFrom(Long.parseLong(str3));
                    }
                    arrayList.add(bounded);
                }
                if (!arrayList.isEmpty() && strSubstring.length() != 0) {
                    RangesSpecifier rangesSpecifier = new RangesSpecifier(strSubstring, arrayList);
                    if (RangesSpecifier.isValid$default(rangesSpecifier, null, 1, null)) {
                        return rangesSpecifier;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static final List<njj> toLongRanges(List<? extends ContentRange> list, long j) {
        njj njjVar;
        njj njjVar2;
        njj njjVar3;
        list.getClass();
        List<? extends ContentRange> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (ContentRange contentRange : list2) {
            if (contentRange instanceof ContentRange.Bounded) {
                ContentRange.Bounded bounded = (ContentRange.Bounded) contentRange;
                long from = bounded.getFrom();
                long to = bounded.getTo();
                long j2 = j - 1;
                if (to > j2) {
                    to = j2;
                }
                njjVar3 = new njj(from, to);
            } else if (contentRange instanceof ContentRange.TailFrom) {
                long from2 = ((ContentRange.TailFrom) contentRange).getFrom();
                if (j <= Long.MIN_VALUE) {
                    njj.e.getClass();
                    njjVar2 = njj.f;
                    njjVar3 = njjVar2;
                } else {
                    njjVar = new njj(from2, j - 1);
                    njjVar3 = njjVar;
                }
            } else {
                if (!(contentRange instanceof ContentRange.Suffix)) {
                    k530.a();
                    return null;
                }
                long lastCount = j - ((ContentRange.Suffix) contentRange).getLastCount();
                if (lastCount < 0) {
                    lastCount = 0;
                }
                if (j <= Long.MIN_VALUE) {
                    njj.e.getClass();
                    njjVar2 = njj.f;
                    njjVar3 = njjVar2;
                } else {
                    njjVar = new njj(lastCount, j - 1);
                    njjVar3 = njjVar;
                }
            }
            arrayList.add(njjVar3);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((njj) obj).isEmpty()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
