<?php

namespace app\modules\classwise\models;

use Yii;
use app\modules\subject\models\ErpMasterSubject;
use app\modules\teacher\models\ErpMasterTeacher;
use app\modules\classwise\models\ErpSchoolClasswise;
use app\modules\schoolinfo\models\ErpSchoolInformation;
/**
 * This is the model class for table "teacher_subject_mapping".
 *
 * @property int $teacher_sub_id
 * @property string $teacher_sub_uuid
 * @property string $school_uuid
 * @property string $teacher_uuid
 * @property string $subject_uuid
 * @property string $class_uuid
 * @property string $teacher_sub_is_status
 * @property string $teacher_sub_is_deleted
 * @property string $teacher_sub_created_date
 *
 * @property ErpMasterSubject $subjectUu
 * @property ErpMasterTeacher $teacherUu
 * @property ErpSchoolClasswise $classUu
 * @property ErpSchoolInformation $schoolUu
 */
class TeacherSubjectMapping extends \yii\db\ActiveRecord
{
    /**
     * @inheritdoc
     */
    public static function tableName()
    {
        return 'teacher_subject_mapping';
    }

    /**
     * @inheritdoc
     */
    public function rules()
    {
        return [
            [['teacher_sub_uuid', 'school_uuid', 'teacher_uuid', 'subject_uuid', 'class_uuid', 'teacher_sub_created_date'], 'required'],
            [['teacher_sub_is_status', 'teacher_sub_is_deleted'], 'string'],
            [['teacher_sub_created_date'], 'safe'],
            [['teacher_sub_uuid', 'school_uuid', 'teacher_uuid', 'subject_uuid', 'class_uuid'], 'string', 'max' => 128],
            [['teacher_sub_uuid'], 'unique'],
            [['subject_uuid', 'class_uuid'], 'unique', 'targetAttribute' => ['subject_uuid', 'class_uuid']],
            [['subject_uuid'], 'exist', 'skipOnError' => true, 'targetClass' => ErpMasterSubject::className(), 'targetAttribute' => ['subject_uuid' => 'subject_uuid']],
            [['teacher_uuid'], 'exist', 'skipOnError' => true, 'targetClass' => ErpMasterTeacher::className(), 'targetAttribute' => ['teacher_uuid' => 'teacher_uuid']],
            [['class_uuid'], 'exist', 'skipOnError' => true, 'targetClass' => ErpSchoolClasswise::className(), 'targetAttribute' => ['class_uuid' => 'classwise_uuid']],
            [['school_uuid'], 'exist', 'skipOnError' => true, 'targetClass' => ErpSchoolInformation::className(), 'targetAttribute' => ['school_uuid' => 'school_uuid']],
        ];
    }

    /**
     * @inheritdoc
     */
    public function attributeLabels()
    {
        return [
            'teacher_sub_id' => 'Teacher Sub ID',
            'teacher_sub_uuid' => 'Teacher Sub Uuid',
            'school_uuid' => 'School Uuid',
            'teacher_uuid' => 'Teacher Name',
            'subject_uuid' => 'Subject Name',
            'class_uuid' => 'Class Uuid',
            'teacher_sub_is_status' => 'Teacher Sub Is Status',
            'teacher_sub_is_deleted' => 'Teacher Sub Is Deleted',
            'teacher_sub_created_date' => 'Teacher Sub Created Date',
        ];
    }

    /**
     * @return \yii\db\ActiveQuery
     */
    public function getSubjectUu()
    {
        return $this->hasOne(ErpMasterSubject::className(), ['subject_uuid' => 'subject_uuid']);
    }

    /**
     * @return \yii\db\ActiveQuery
     */
    public function getTeacherUu()
    {
        return $this->hasOne(ErpMasterTeacher::className(), ['teacher_uuid' => 'teacher_uuid']);
    }

    /**
     * @return \yii\db\ActiveQuery
     */
    public function getClassUu()
    {
        return $this->hasOne(ErpSchoolClasswise::className(), ['classwise_uuid' => 'class_uuid']);
    }

    /**
     * @return \yii\db\ActiveQuery
     */
    public function getSchoolUu()
    {
        return $this->hasOne(ErpSchoolInformation::className(), ['school_uuid' => 'school_uuid']);
    }

    /**
     * @inheritdoc
     * @return TeacherSubjectMappingQuery the active query used by this AR class.
     */
    public static function find()
    {
        return new TeacherSubjectMappingQuery(get_called_class());
    }
}
