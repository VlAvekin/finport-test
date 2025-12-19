package com.vladaviekin.finport.test.loader.svc.dto.download.result;


import com.vladaviekin.finport.test.loader.svc.dto.download.event.DownloadEventJsonViews;
import com.vladaviekin.finport.test.loader.svc.dto.user.UserSourceJsonViews;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

public class DownloadResultJsonViews {

    public interface Short extends UserSourceJsonViews.Short, DownloadEventJsonViews.Short {}

}
