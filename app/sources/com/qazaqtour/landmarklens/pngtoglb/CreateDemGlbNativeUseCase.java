package com.qazaqtour.landmarklens.pngtoglb;

import defpackage.jz4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011JL\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0082 ¢\u0006\u0002\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/qazaqtour/landmarklens/pngtoglb/CreateDemGlbNativeUseCase;", "", "<init>", "()V", "glbFromPngs", "", "tiles", "", "Lcom/qazaqtour/landmarklens/pngtoglb/NativeTile;", "outFile", "", "tileSource", "Lcom/qazaqtour/landmarklens/pngtoglb/TileSource;", "downSamplingConfig", "Lcom/qazaqtour/landmarklens/pngtoglb/DownSamplingConfig;", "includeJson", "", "(Ljava/util/List;Ljava/lang/String;Lcom/qazaqtour/landmarklens/pngtoglb/TileSource;Lcom/qazaqtour/landmarklens/pngtoglb/DownSamplingConfig;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tileSizePx", "", "tileSourceOrdinal", "([[Lcom/qazaqtour/landmarklens/pngtoglb/NativeTile;Ljava/lang/String;IILcom/qazaqtour/landmarklens/pngtoglb/DownSamplingConfig;Z)V", "Companion", "png_to_glb_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreateDemGlbNativeUseCase {
    static {
        System.loadLibrary("png_to_glb");
    }

    private final native void glbFromPngs(NativeTile[][] tiles, String outFile, int tileSizePx, int tileSourceOrdinal, DownSamplingConfig downSamplingConfig, boolean includeJson);

    public static /* synthetic */ Object glbFromPngs$default(CreateDemGlbNativeUseCase createDemGlbNativeUseCase, List list, String str, TileSource tileSource, DownSamplingConfig downSamplingConfig, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return createDemGlbNativeUseCase.glbFromPngs((List<? extends List<NativeTile>>) list, str, tileSource, downSamplingConfig, z, (Continuation<? super Unit>) continuation);
    }

    public final Object glbFromPngs(List<? extends List<NativeTile>> list, String str, TileSource tileSource, DownSamplingConfig downSamplingConfig, boolean z, Continuation<? super Unit> continuation) {
        List<? extends List<NativeTile>> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((NativeTile[]) ((List) it.next()).toArray(new NativeTile[0]));
        }
        glbFromPngs((NativeTile[][]) arrayList.toArray(new NativeTile[0][]), str, tileSource.getTileSizePx(), tileSource.getOrdinal(), downSamplingConfig, z);
        return Unit.a;
    }

    public static /* synthetic */ void glbFromPngs$default(CreateDemGlbNativeUseCase createDemGlbNativeUseCase, NativeTile[][] nativeTileArr, String str, int i, int i2, DownSamplingConfig downSamplingConfig, boolean z, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            z = false;
        }
        createDemGlbNativeUseCase.glbFromPngs(nativeTileArr, str, i, i2, downSamplingConfig, z);
    }
}
