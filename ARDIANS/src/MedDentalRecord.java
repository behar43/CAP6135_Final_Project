package ARDIANS;

public class MedDentalRecord
{
    private Boolean NoBox;
    private Boolean YesBox;

    public MedDentalRecord()
    {
        NoBox = false;
        YesBox = false;
    }
    public void setNoBox(Boolean NoParam)
    {
        NoBox = NoParam;
    }
    public void setYesBox(Boolean YesParam)
    {
        YesBox = YesParam;
    }
    public Boolean getNoBox()
    {
        return NoBox;
    }
    public Boolean getYesBox()
    {
        return YesBox;
    }
}
