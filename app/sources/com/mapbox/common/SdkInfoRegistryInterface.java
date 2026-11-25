package com.mapbox.common;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface SdkInfoRegistryInterface {
    List<SdkInformation> getSdkInformation();

    void registerSdkInformation(SdkInformation sdkInformation);
}
