#include <iostream>
#include "mpi.h"

using namespace std;

//solutie: (1, 2, -1, 0, 1, -2, 3, 1)

int main(int argc, char* argv[])
{
	int rank, count;
	MPI_Status status;
	MPI_Init(&argc, &argv);
	MPI_Comm_size(MPI_COMM_WORLD, &count);
	MPI_Comm_rank(MPI_COMM_WORLD, &rank);

	int A[8][9] = {
        {  2,  3,  5,  2,  6,  9,  1,  5,  -1 }, // ecuația 1
        {  1,  2,  3,  4,  5,  6,  7,  8,  24 }, // ecuația 2
        {  3, -1,  2,  5, -1,  4,  2,  1,  -3 }, // ecuația 3
        {  4,  3, -1,  2,  1,  1,  5, -2,  23 }, // ecuația 4
        {  2,  1,  4,  3,  2, -1,  1,  6,  13 }, // ecuația 5
        {  1,  3,  2, -1,  4,  5,  2,  1,   6 }, // ecuația 6
        {  5,  2,  1,  4, -1,  3,  1,  2,   6 }, // ecuația 7
        {  3,  1,  5,  2,  1,  2,  4,  1,  10 }  // ecuația 8
    };

    //fiecare proces ia linia lui
    int row[9] = { 0 };
    for (int j = 0; j < count + 1; j++)
        row[j] = A[rank][j];

    for (int k = 0; k < count; k++)
    {
        int pivot_row[9] = { 0 };

        if (rank == k)
        {
            int pivot = row[k];
            if (pivot)
            {
                for (int j = 0; j < count + 1; j++)
                {
                    row[j] /= pivot;
                }
            }

            //trimitere linie pivot
            for (int p = k + 1; p < count; p++)
            {
                MPI_Send(row, 9, MPI_INT, p, 0, MPI_COMM_WORLD);
                cout << rank << " a trimis linia la " << p << endl;
            }
        } 
        else if (rank > k)
        {
            MPI_Recv(pivot_row, 9, MPI_INT, MPI_ANY_SOURCE, 0, MPI_COMM_WORLD, &status);
            cout << rank << " a primit linia de la " << status.MPI_SOURCE << endl;

            int factor = row[k];
            for (int j = 0; j < count + 1; j++)
            {
                row[j] -= factor * pivot_row[j];
            }
        }

        MPI_Barrier(MPI_COMM_WORLD);
    }

    int A_final[8][9];

    MPI_Gather(row, 9, MPI_INT, A_final, 9, MPI_INT, 0, MPI_COMM_WORLD);

    if (rank == 0)
    {
        cout << "\nMatricea triunghiulara superioara:\n";
        for (int i = 0; i < 8; i++)
        {
            for (int j = 0; j < 9; j++)
                cout << A_final[i][j] << " ";
            cout << endl;
        }
    }


	MPI_Finalize();

}