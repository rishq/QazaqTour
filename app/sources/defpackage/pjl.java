package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pjl {
    public static final pjl Denied;
    public static final pjl DeniedPermanently;
    public static final pjl Granted;
    public static final pjl NotRequested;
    public static final pjl RequestAgain;
    public static final /* synthetic */ pjl[] b;
    public static final /* synthetic */ yra c;

    static {
        pjl pjlVar = new pjl("NotRequested", 0);
        NotRequested = pjlVar;
        pjl pjlVar2 = new pjl("Granted", 1);
        Granted = pjlVar2;
        pjl pjlVar3 = new pjl("Denied", 2);
        Denied = pjlVar3;
        pjl pjlVar4 = new pjl("DeniedPermanently", 3);
        DeniedPermanently = pjlVar4;
        pjl pjlVar5 = new pjl("RequestAgain", 4);
        RequestAgain = pjlVar5;
        pjl[] pjlVarArr = {pjlVar, pjlVar2, pjlVar3, pjlVar4, pjlVar5};
        b = pjlVarArr;
        c = new yra(pjlVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pjl valueOf(String str) {
        return (pjl) Enum.valueOf(pjl.class, str);
    }

    public static pjl[] values() {
        return (pjl[]) b.clone();
    }

    public final uvp firstIn(Map<uvp, ? extends pjl> map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<uvp, ? extends pjl> entry : map.entrySet()) {
            if (entry.getValue() == this) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (uvp) CollectionsKt.V(linkedHashMap.keySet());
    }

    public final boolean isGranted() {
        return this == Granted;
    }
}
