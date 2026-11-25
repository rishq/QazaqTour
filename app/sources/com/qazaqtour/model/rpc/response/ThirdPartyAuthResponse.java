package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import defpackage.ixp;
import defpackage.wq10;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class ThirdPartyAuthResponse extends LoginRegisterResponse {
    Boolean is_sign_up;

    public ThirdPartyAuthResponse(Meta meta, ixp ixpVar, wq10 wq10Var, Boolean bool, Boolean bool2) {
        super(meta, ixpVar, wq10Var, bool2);
        this.is_sign_up = bool;
    }

    public Boolean isSignUp() {
        return this.is_sign_up;
    }
}
