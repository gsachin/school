package com.schools.myapplication.Util;

import com.schools.myapplication.Models.ParentLoginRequest;
import com.schools.myapplication.Models.StudentFeedbackItem;
import com.schools.myapplication.RequestModels.AnouncementRequest;
import com.schools.myapplication.RequestModels.ApplyLeaveRequest;
import com.schools.myapplication.RequestModels.ChildrenRequest;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.RequestModels.GetExamCalenderRequest;
import com.schools.myapplication.RequestModels.GetExamTypeRequest;
import com.schools.myapplication.RequestModels.GetHomeworkListRequest;
import com.schools.myapplication.RequestModels.GetSubjectListRequest;
import com.schools.myapplication.RequestModels.GetTimeTableRequest;
import com.schools.myapplication.RequestModels.LoginRequest;
import com.schools.myapplication.RequestModels.PostHomeworkRequest;
import com.schools.myapplication.RequestModels.RegistrationRequest;
import com.schools.myapplication.RequestModels.ReportCardGetRequest;
import com.schools.myapplication.RequestModels.StudentGetFeedbackRequest;
import com.schools.myapplication.RequestModels.StudentRequest;
import com.schools.myapplication.RequestModels.TRegistrationRequest;
import com.schools.myapplication.RequestModels.TeacherGetFeedbackRequest;
import com.schools.myapplication.RequestModels.TeacherGetStudentAttendanceRequest;
import com.schools.myapplication.RequestModels.TeacherUpdateFeedbackRequest;
import com.schools.myapplication.RequestModels.TeacherUpdateStudentAttendanceRequest;
import com.schools.myapplication.RequestModels.TimeTableRequest;
import com.schools.myapplication.ResponseModels.AcedemicCalendarResponse;
import com.schools.myapplication.ResponseModels.AnouncementResponse;
import com.schools.myapplication.ResponseModels.ApplyLeaveResponse;
import com.schools.myapplication.ResponseModels.AttendanceResponse;
import com.schools.myapplication.ResponseModels.ChildListResponse;
import com.schools.myapplication.ResponseModels.ChildrenResponse;
import com.schools.myapplication.ResponseModels.GetExamCalenderResponse;
import com.schools.myapplication.ResponseModels.GetExamTypeResponse;
import com.schools.myapplication.ResponseModels.GetHomeWorkListResponse;
import com.schools.myapplication.ResponseModels.GetSubjectResponse;
import com.schools.myapplication.ResponseModels.GetTimeTableResponse;
import com.schools.myapplication.ResponseModels.LeaveStatusResponse;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.ParentLoginResponse;
import com.schools.myapplication.ResponseModels.PostHomeWorkResponse;
import com.schools.myapplication.ResponseModels.RegistrationResponse;
import com.schools.myapplication.ResponseModels.ReportCardGetResponse;
import com.schools.myapplication.ResponseModels.StudentFeedbackResponse;
import com.schools.myapplication.ResponseModels.TRegistrationResponse;
import com.schools.myapplication.ResponseModels.TeacherClassResponse;
import com.schools.myapplication.ResponseModels.TeacherFeedbackResponse;
import com.schools.myapplication.ResponseModels.TeacherGetStudentAttendanceResponse;
import com.schools.myapplication.ResponseModels.TeacherUpdateFeedbackResponse;
import com.schools.myapplication.ResponseModels.TeacherUpdateResponse;
import com.schools.myapplication.ResponseModels.TimeTableResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/**
 * Created by Sateesh on 1/21/18.
 */

public interface APIInterface {

    @POST("/backend/mobileapi/web/index.php/v1/academiccalendar ")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<AcedemicCalendarResponse> getAcedemicCalendarItems(@Body CommonRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<TRegistrationResponse> sendRegistrationRequest(@Body TRegistrationRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/login")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<LoginResponse> sendLoginRequest(@Body LoginRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/academiccalendar/getnotifications")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<AnouncementResponse> getAnounceMents(@Body CommonRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/getteacherclass")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<TeacherClassResponse> getTeacherClasses(@Body CommonRequest body);

    // http://education.thelifetracking.com/backend/mobileapi/web/index.php/v1/teacher/getexamcalendar 
    @POST("backend/mobileapi/web/index.php/v1/teacher/getexamcalendar")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<TimeTableResponse> getTimeTable(@Body TimeTableRequest body);

    //@POST("/backend/mobileapi/web/index.php/v1/teacher/getstudentfeedback")
    @POST("/backend/mobileapi/web/index.php/v1/teacher/getstudent")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<TeacherFeedbackResponse> getTeacherFeedback(@Body TeacherGetFeedbackRequest body);


    @POST("/backend/mobileapi/web/index.php/v1/teacher/studentfeedback")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<TeacherUpdateFeedbackResponse> postTeacherFeedback(@Body TeacherUpdateFeedbackRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/getstudent")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<TeacherGetStudentAttendanceResponse> getTeacherAttendance(@Body TeacherGetStudentAttendanceRequest body);

//    @POST("/backend/mobileapi/web/index.php/v1/teacher/getstudentattendance")
//    @Headers({ "Content-Type: application/json;charset=UTF-8"})
//    Call<TeacherGetStudentAttendanceResponse> getTeacherAttendance(@Body TeacherGetStudentAttendanceRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/studentattendance")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<TeacherUpdateResponse> postTeacherAttendance(@Body TeacherUpdateStudentAttendanceRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/studentlisting")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<ReportCardGetResponse> getStudentsListReportCard(@Body ReportCardGetRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/getleavestatus")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<LeaveStatusResponse> getLeaveStudentsList(@Body ReportCardGetRequest body);


    @POST("/backend/mobileapi/web/index.php/v1/parent/register")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<RegistrationResponse> sendParentRegistrationRequest(@Body RegistrationRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/parent/login")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<ParentLoginResponse> sendParnetLoginRequest(@Body ParentLoginRequest body);


    @POST("/backend/mobileapi/web/index.php/v1/parent/getchild")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<ChildrenResponse> GetChildList(@Body ChildrenRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/gettimetable")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<GetTimeTableResponse> GetTimeTable(@Body GetTimeTableRequest body);


    @POST("/backend/mobileapi/web/index.php/v1/parent/examtype")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<GetExamTypeResponse> GetExamType(@Body GetExamTypeRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/getexamcalendar")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<GetExamCalenderResponse> GetExamCalender(@Body GetExamCalenderRequest body);

//    @POST("/backend/mobileapi/web/index.php/v1/parent/studentattendance")
//    @Headers({ "Content-Type: application/json;charset=UTF-8"})
//    Call<AttendanceResponse> getStudentAttendance(@Body StudentRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/getstudentattendancedetail")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<AttendanceResponse> getStudentAttendance(@Body StudentRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/teacher/getclasswisesubject")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<GetSubjectResponse> getSubjectList(@Body GetSubjectListRequest body);

    //http://education.thelifetracking.com/backend/mobileapi/web/index.php/v1/parent/getstudenthomework
    //
    //http://education.thelifetracking.com/backend/mobileapi/web/index.php/v1/teacher/studenthomework
    @POST("/backend/mobileapi/web/index.php/v1/teacher/studenthomework")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<PostHomeWorkResponse> PostHomework(@Body PostHomeworkRequest body);

    @POST("/backend/mobileapi/web/index.php/v1/parent/getstudenthomework")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<GetHomeWorkListResponse> GetHomeworkList(@Body GetHomeworkListRequest body);

    //http://education.thelifetracking.com/backend/mobileapi/web/index.php/v1/parent/studentleave

    @POST("/backend/mobileapi/web/index.php/v1/parent/studentleave")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<ApplyLeaveResponse> ApplyLeave(@Body ApplyLeaveRequest body);

    //http://education.thelifetracking.com/backend/mobileapi/web/index.php/v1/parent/studentfeedback
    @POST("/backend/mobileapi/web/index.php/v1/parent/studentfeedback")
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<StudentFeedbackResponse> getStudentFeedback(@Body StudentGetFeedbackRequest body);

}
