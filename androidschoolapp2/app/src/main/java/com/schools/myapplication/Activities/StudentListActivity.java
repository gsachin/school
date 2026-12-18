package com.schools.myapplication.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.SupportActivity;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;

import com.schools.myapplication.Adapters.StudentDashBoardAdaptor;
import com.schools.myapplication.Adapters.StudentListAdapter;
import com.schools.myapplication.Models.ChildModel;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.ChildrenRequest;
import com.schools.myapplication.RequestModels.LoginRequest;
import com.schools.myapplication.ResponseModels.ChildrenResponse;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.ParentLoginResponse;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class StudentListActivity extends ActiobBarActivity {
    //ImageView imageView;
    private String TAG = "StudentAtivity";
    private ArrayList<StudentModel> studentModelList;
    private APIInterface mService;
    private ProgressBarHandler progressBarHandler;
    private RecyclerView recyclerView;
    private String imageUrl = "https://www.google.com/imgres?imgurl=https%3A%2F%2Fcdn.pixabay.com%2Fphoto%2F2013%2F07%2F13%2F12%2F07%2Favatar-159236_960_720.png&imgrefurl=https%3A%2F%2Fpixabay.com%2Fen%2Favatar-person-neutral-man-blank-159236%2F&docid=tbMnzM3TLN5ycM&tbnid=75_imMeXMQD6kM%3A&vet=10ahUKEwiH4vzMionaAhUG3FMKHZwyD8QQMwh8KAAwAA..i&w=807&h=720&client=safari&bih=759&biw=996&q=blank%20image&ved=0ahUKEwiH4vzMionaAhUG3FMKHZwyD8QQMwh8KAAwAA&iact=mrc&uact=8";
     private ArrayList<StudentModel> populateStudentModel(ArrayList<ChildModel> childModelList){

        studentModelList = new ArrayList<StudentModel>();
         //(String name, String rollNo, String studentClass, String section, String small_Icon, String image_Url)
         for (ChildModel childModel:childModelList) {

             //studentModelList.add(new StudentModel(childModel.getName(),childModel.getRollNo().toString() ,childModel.getSchollUuid(),childModel.getStudentUuid(), childModel.getClassUuid(),childModel.getSectionUuid(),childModel.getStudentClass(),childModel.getSection(),"rahul_small","http://epmgaa.media.clients.ellingtoncms.com/img/croppedphotos/2013/10/23/student_testing_t580.jpg"));
             //https://www.google.com/imgres?imgurl=https%3A%2F%2Fcdn.pixabay.com%2Fphoto%2F2013%2F07%2F13%2F12%2F07%2Favatar-159236_960_720.png&imgrefurl=https%3A%2F%2Fpixabay.com%2Fen%2Favatar-person-neutral-man-blank-159236%2F&docid=tbMnzM3TLN5ycM&tbnid=75_imMeXMQD6kM%3A&vet=10ahUKEwiH4vzMionaAhUG3FMKHZwyD8QQMwh8KAAwAA..i&w=807&h=720&client=safari&bih=759&biw=996&q=blank%20image&ved=0ahUKEwiH4vzMionaAhUG3FMKHZwyD8QQMwh8KAAwAA&iact=mrc&uact=8
             studentModelList.add(new StudentModel(childModel.getName(),childModel.getRollNo().toString() ,childModel.getSchollUuid(),childModel.getStudentUuid(), childModel.getClassUuid(),childModel.getSectionUuid(),childModel.getStudentClass(),childModel.getSection(),imageUrl,imageUrl));

         }
       //  studentModelList.add(new StudentModel("Disha Singh","1002","3 rd","A","disha_small","https://16815-presscdn-0-13-pagely.netdna-ssl.com/wp-content/uploads/2015/09/test-taking.151008.jpg"));
         return studentModelList;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mService = APIClient.getClient().create(APIInterface.class);
        setContentView(R.layout.activity_main);
        recyclerView = (RecyclerView)findViewById(R.id.studentListId);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        progressBarHandler = new ProgressBarHandler(StudentListActivity.this);
        ParentLoginResponse parentDetails = AppPreferences.getParentDetails(StudentListActivity.this);
        //int spacingInPixels = getResources().getDimensionPixelSize(R.dimen.item_offset);
        //recyclerView.addItemDecoration(new SpacesItemDecoration(spacingInPixels));
        //recyclerView.setAdapter(new StudentListAdapter(studentModelList));
        ParentLoginResponse parentLoginRespons = AppPreferences.getParentDetails(StudentListActivity.this);
        ChildrenRequest childrenRequest = new ChildrenRequest(parentLoginRespons.getParentPhoneNo());
        getChildDetails(childrenRequest);


        super.loadSettingsMenuWithLayout("user_menu");

    }

    public void getChildDetails(ChildrenRequest body) {

        Log.e(TAG, "Ready to submit post to API."+body);

        mService.GetChildList(body).enqueue(new Callback<ChildrenResponse>() {
            @Override
            //public void onResponse(Call<ChildrenResponse> call, Response<ChildrenResponse> response) {
            public void onResponse(Call<ChildrenResponse> call, Response<ChildrenResponse> response) {
                progressBarHandler.hide();
                if(response.isSuccessful()) {

                    //showProgress(false);

                    ChildrenResponse loginResponse = (ChildrenResponse)response.body().getResponse();
                   // Log.e(TAG, "post submitted to API :"+loginResponse.getMessage()+": "+loginResponse.getTeacherDetails().get("teacher_uuid"));

                    if(loginResponse.getStatus()!=null && loginResponse.getStatus() == 200){
                        //AppPreferences.setTeacherDetails(StudentListActivity.this,loginResponse);
                        populateStudentModel(loginResponse.getStudentArrayList());
                        StudentListAdapter adapter = new StudentListAdapter(studentModelList);
                        recyclerView.setAdapter(adapter);
                        adapter.setOnItemClickListener(new StudentListAdapter.OnItemClickListener() {
                            @Override
                            public void onItemClick(View view, int position) {
                            AppPreferences.setStudentDetails(StudentListActivity.this,studentModelList.get(position));
                            Intent intent = new Intent(StudentListActivity.this, DashboardActivity.class);
                            //intent.putExtra("Student", studentModelList.get(position));
                            startActivity(intent);
                            }
                        });
                    }else{

                        Utilities.showAlertView("System Error Please try again", StudentListActivity.this);
                    }
                }
            }

            @Override
            public void onFailure(Call<ChildrenResponse> call, Throwable t) {
                //showProgress(false);
                progressBarHandler.hide();
                Log.e(TAG, "Unable to submit post to API.");
            }
        });
    }

}
