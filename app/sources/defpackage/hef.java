package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hef {
    public static final Serializable a(List list) {
        try {
            ect ectVar = gct.c;
            ArrayList<gef.a> arrayListS = CollectionsKt.S(list);
            ArrayList arrayList = new ArrayList(jz4.q(10, arrayListS));
            for (gef.a aVar : arrayListS) {
                if (aVar.getTheme() == null) {
                    throw new IllegalStateException("Theme required");
                }
                Long id = aVar.getId();
                if (id == null) {
                    throw new IllegalStateException("Guide ID required");
                }
                long jLongValue = id.longValue();
                String str = aVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                if (str == null) {
                    throw new IllegalStateException("Title required");
                }
                String basePhotoUrl = aVar.getBasePhotoUrl();
                if (basePhotoUrl == null) {
                    throw new IllegalStateException("Base photo URL required");
                }
                String backgroundHexColor = aVar.getTheme().getBackgroundHexColor();
                if (backgroundHexColor == null) {
                    throw new IllegalStateException("Background hex color required");
                }
                String blockQuoteHexColor = aVar.getTheme().getBlockQuoteHexColor();
                if (blockQuoteHexColor == null) {
                    throw new IllegalStateException("Block quote hex color required");
                }
                arrayList.add(new zdf(jLongValue, str, basePhotoUrl, new kcf(backgroundHexColor, blockQuoteHexColor)));
            }
            return arrayList;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Serializable b(List list) {
        try {
            ect ectVar = gct.c;
            ArrayList<gef.b> arrayListS = CollectionsKt.S(list);
            ArrayList arrayList = new ArrayList(jz4.q(10, arrayListS));
            for (gef.b bVar : arrayListS) {
                String name = bVar.getName();
                if (name == null) {
                    throw new IllegalStateException("Location name required");
                }
                Boolean bool = bVar.getDefault();
                if (bool == null) {
                    throw new IllegalStateException("Default required");
                }
                boolean zBooleanValue = bool.booleanValue();
                Object objC = c(bVar);
                hzg.W(objC);
                bef befVar = (bef) objC;
                Integer numResults = bVar.getNumResults();
                if (numResults == null) {
                    throw new IllegalStateException("Result count required");
                }
                int iIntValue = numResults.intValue();
                Integer numGuides = bVar.getNumGuides();
                if (numGuides == null) {
                    throw new IllegalStateException("Trail count required");
                }
                arrayList.add(new cef(name, befVar, zBooleanValue, iIntValue, numGuides.intValue()));
            }
            return arrayList;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object c(gef.b bVar) {
        try {
            ect ectVar = gct.c;
            Long mainCountryId = bVar.getMainCountryId();
            if (mainCountryId == null) {
                throw new IllegalStateException("Main Country ID required");
            }
            long jLongValue = mainCountryId.longValue();
            List locationIds = bVar.getLocationIds();
            if (locationIds == null) {
                throw new IllegalStateException("Location IDs required");
            }
            List list = locationIds;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new aef(((Number) it.next()).longValue()));
            }
            String locationType = bVar.getLocationType();
            if (locationType == null) {
                throw new IllegalStateException("Location type required");
            }
            String locationAttribute = bVar.getLocationAttribute();
            if (locationAttribute != null) {
                return new bef(jLongValue, arrayList, locationType, locationAttribute);
            }
            throw new IllegalStateException("Location attribute required");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
