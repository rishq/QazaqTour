package defpackage;

import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class k5y {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[MapOptionsArgs.InitialTab.values().length];
        try {
            iArr[MapOptionsArgs.InitialTab.BaseMap.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapOptionsArgs.InitialTab.Conditions.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MapOptionsArgs.InitialTab.Extras.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
