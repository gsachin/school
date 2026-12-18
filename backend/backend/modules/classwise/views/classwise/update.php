<?php

use yii\helpers\Html;

/* @var $this yii\web\View */
/* @var $model app\modules\classwise\models\ErpSchoolClasswise */

$this->title = 'Update Erp School Classwise: '.$this->title;
$this->params['breadcrumbs'][] = ['label' => 'School Classwises', 'url' => ['index']];
$this->params['breadcrumbs'][] = ['label' => $model->classwise_id, 'url' => ['view', 'id' => $model->classwise_id]];
$this->params['breadcrumbs'][] = 'Update';
?>
<div class="row">
	<div class="col-xs-12 col-sm-9 col-md-9 col-lg-9">
		<h1 class="page-title txt-color-blueDark">
			
			<!-- PAGE HEADER -->
			<i class="fa-fw fa fa-pencil-square-o"></i> 
				Dashboard
			<span>>  
				Update Class
			</span>
		</h1>
	</div>
</div>
<!-- widget grid -->
<section id="widget-grid" class="">


	<!-- START ROW -->

	<div class="row">

		<!-- NEW COL START -->
		<article class="col-sm-12 col-md-12 col-lg-12">
			
			<!-- Widget ID (each widget will need unique ID)-->
			<div class="jarviswidget" id="wid-id-1" data-widget-editbutton="false" data-widget-custombutton="false">

				<header>
					<span class="widget-icon"> <i class="fa fa-edit"></i> </span>
					<h2>Update Class Information Form </h2>				
					
				</header>

				<!-- widget div-->
				<div>
					
					<!-- widget edit box -->
					<div class="jarviswidget-editbox">
						<!-- This area used as dropdown edit box -->
						
					</div>
					<!-- end widget edit box -->
					
					<!-- widget content -->
					<div class="widget-body no-padding">
						
						<!-- end widget grid -->
						<?= $this->render('_form', [
                            'model' => $model,
							'sectiondetail' => $sectiondetail,
						    'teacherdetail' => $teacherdetail,
							'subjectdetail' => $subjectdetail,
							'teacher' => $teacher,
							'action' => $action
                        ]) ?>

					</div>
					<!-- end widget content -->
					
				</div>
				<!-- end widget div -->
				
			</div>


		</article>
	

	</div>

	<!-- END ROW -->
</section>



