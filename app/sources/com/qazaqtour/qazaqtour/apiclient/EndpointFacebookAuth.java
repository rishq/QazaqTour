package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.ThirdPartyAuthResponse;
import com.appsflyer.AdRevenueScheme;
import defpackage.dvc;
import defpackage.lro;
import defpackage.mud;
import defpackage.qgn;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Ji\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\t2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointFacebookAuth;", "", "", "facebookId", "facebookToken", "expires", "", "latitude", "longitude", "", "isMetric", AdRevenueScheme.COUNTRY, "appsflyerId", "Lqgn;", "Lcom/qazaqtour/model/rpc/response/ThirdPartyAuthResponse;", "linkFacebook", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDZLjava/lang/String;Ljava/lang/String;)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointFacebookAuth {
    @mud
    @lro("facebook/login")
    qgn<ThirdPartyAuthResponse> linkFacebook(@dvc("facebook_id") String facebookId, @dvc("facebook_token") String facebookToken, @dvc("facebook_expires") String expires, @dvc("latitude") double latitude, @dvc("longitude") double longitude, @dvc("metric") boolean isMetric, @dvc(AdRevenueScheme.COUNTRY) String country, @dvc("appsflyer_id") String appsflyerId);
}
