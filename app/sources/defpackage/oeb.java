package defpackage;

import com.qazaqtour.model.UnitDistanceTypeAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oeb {
    private final xvh gson$delegate = myh.b(new bk(14));

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001¨\u0006\u0005"}, d2 = {"oeb$a", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/ArrayList;", "Lyob$b;", "Lkotlin/collections/ArrayList;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class a extends TypeToken<ArrayList<yob.b>> {
    }

    private final Gson getGson() {
        return (Gson) this.gson$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson gson_delegate$lambda$0() {
        return new GsonBuilder().registerTypeAdapter(lb10.class, new UnitDistanceTypeAdapter()).create();
    }

    public final String fromItemSubType(cpb cpbVar) {
        if (cpbVar != null) {
            return cpbVar.toString();
        }
        return null;
    }

    public final yob.a toExploreCollectionSearchInfo(String str) {
        if (str != null) {
            return (yob.a) getGson().fromJson(str, yob.a.class);
        }
        return null;
    }

    public final epb toExploreSearchReviewItem(String str) {
        if (str != null) {
            return (epb) getGson().fromJson(str, epb.class);
        }
        return null;
    }

    public final yob.b toGuideSearchInfo(String str) {
        if (str != null) {
            return (yob.b) getGson().fromJson(str, yob.b.class);
        }
        return null;
    }

    public final cpb toItemSubType(String str) {
        if (str != null) {
            return cpb.valueOf(str);
        }
        return null;
    }

    public final dpb toItemType(String str) {
        str.getClass();
        return dpb.valueOf(str);
    }

    public final List<yob.b> toRelatedGuides(String str) {
        if (str != null) {
            List<yob.b> list = (List) getGson().fromJson(str, new a().getType());
            if (list != null) {
                return list;
            }
        }
        return y9a.b;
    }

    public final yob.c toSponsoredListSearchInfo(String str) {
        if (str != null) {
            return (yob.c) getGson().fromJson(str, yob.c.class);
        }
        return null;
    }

    public final String toString(yob.b bVar) {
        if (bVar == null) {
            return null;
        }
        Gson gson = getGson();
        gson.getClass();
        return gson.toJson(bVar);
    }

    public final String toString(dpb dpbVar) {
        dpbVar.getClass();
        return dpbVar.toString();
    }

    public final String toString(List<yob.b> list) {
        list.getClass();
        return getGson().toJson(list);
    }

    public final String toString(epb epbVar) {
        if (epbVar == null) {
            return null;
        }
        Gson gson = getGson();
        gson.getClass();
        return gson.toJson(epbVar);
    }

    public final String toString(yob.c cVar) {
        if (cVar == null) {
            return null;
        }
        Gson gson = getGson();
        gson.getClass();
        return gson.toJson(cVar);
    }

    public final String toString(yob.a aVar) {
        if (aVar == null) {
            return null;
        }
        Gson gson = getGson();
        gson.getClass();
        return gson.toJson(aVar);
    }
}
