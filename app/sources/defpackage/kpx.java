package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kpx {
    public static final List<String> toExtraReasonsJsonStrings(jpx jpxVar, Gson gson) {
        jpxVar.getClass();
        gson.getClass();
        List<jpx.a> extraReasons = jpxVar.getExtraReasons();
        ArrayList arrayList = new ArrayList(jz4.q(10, extraReasons));
        Iterator<T> it = extraReasons.iterator();
        while (it.hasNext()) {
            arrayList.add(gson.toJson(it.next()));
        }
        return arrayList;
    }

    public static final String toSuggestionContextText(uz5 uz5Var, oop oopVar) {
        jpx.a primaryReason;
        String label;
        uz5Var.getClass();
        oopVar.getClass();
        jpx suggestionContext = uz5Var.getSuggestionContext();
        if (suggestionContext != null && (primaryReason = suggestionContext.getPrimaryReason()) != null && (label = primaryReason.getLabel()) != null) {
            return label;
        }
        k8j location = uz5Var.getUser().getLocation();
        location.getClass();
        Context context = ((gn3) oopVar).b;
        context.getClass();
        Resources resources = context.getResources();
        resources.getClass();
        return bb20.K(resources, location.getCity(), location.getRegionName(), location.getCountryName());
    }

    public static final List<String> toExtraReasonsJsonStrings(kr10 kr10Var, Gson gson) {
        kr10Var.getClass();
        gson.getClass();
        List list = kr10Var.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(gson.toJson(it.next()));
        }
        return arrayList;
    }
}
