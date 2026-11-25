package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lm implements eaz {
    public final /* synthetic */ byte b;
    public final Set c;

    public lm(byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = luv.b(s2l.u);
                break;
            default:
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                nn3.Companion.getClass();
                if (mn3.a() != nn3.Prod) {
                    linkedHashSet.add(gjk.s);
                }
                linkedHashSet.add(e3o.t);
                linkedHashSet.add(evg.u);
                linkedHashSet.add(w2l.t);
                linkedHashSet.add(fb20.r);
                linkedHashSet.add(s2l.u);
                this.c = linkedHashSet;
                break;
        }
    }

    @Override // defpackage.eaz
    public final String getId() {
        switch (this.b) {
            case 0:
                return "ActivityTagsViewModel";
            default:
                return "RecorderContentManagerMapVerifierStrategyTraceIdentifier";
        }
    }

    @Override // defpackage.eaz
    public final Set getTargets() {
        byte b = this.b;
        Set set = this.c;
        switch (b) {
            case 0:
                return (LinkedHashSet) set;
            default:
                return set;
        }
    }
}
